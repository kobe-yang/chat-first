package com.fox.chat.first.server.server.handler;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import com.fox.chat.first.server.service.AuthTokenService;
import com.fox.chat.first.server.service.ChatService;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *  自定义助手类
 */
// TextWebSocketFrame: 在netty中，是用于为websocket专门处理文本数据对象，frame是消息的载体
@Component
@ChannelHandler.Sharable
public class ChatHandler extends SimpleChannelInboundHandler<TextWebSocketFrame> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ChatHandler.class);
    private static final ObjectMapper MAPPER = new ObjectMapper();

    // demo内存session：userId -> channel
    private static final Map<Long, Channel> USER_CHANNELS = new ConcurrentHashMap<>();
    private static final Map<Channel, Long> CHANNEL_USERS = new ConcurrentHashMap<>();

    @Autowired
    private AuthTokenService authTokenService;

    @Autowired
    private ChatService chatService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, TextWebSocketFrame frame) throws Exception {
        String text = frame.text();
        JsonNode root = MAPPER.readTree(text);
        String type = root.path("type").asText();
        System.out.println("Received ws message: " + text);
        switch (type) {
            case "auth":
                handleAuth(ctx, root.path("userId").asLong(), root.path("token").asText(), root.path("deviceId").asText());
                break;
            case "heartbeat":
                ctx.channel().writeAndFlush(new TextWebSocketFrame("{\"type\":\"heartbeat_ack\"}"));
                break;
            case "single_chat":
                handleSingleChat(ctx, root.path("data"));
                break;
            case "read_confirm":
                // 可扩展：更新已读状态
                break;
            default:
                LOGGER.warn("Unknown ws type: {}", type);
        }
    }

    private void handleAuth(ChannelHandlerContext ctx, long userId, String token, String deviceId) {
        System.out.println("Auth attempt: userId=" + userId + ", token=" + token + ", deviceId=" + deviceId);
        if (userId <= 0 || token == null || token.isEmpty() || !authTokenService.validate(userId, token)) {
            ctx.channel().writeAndFlush(new TextWebSocketFrame("{\"type\":\"error\",\"message\":\"认证失败\"}"));
            return;
        }
        USER_CHANNELS.put(userId, ctx.channel());
        CHANNEL_USERS.put(ctx.channel(), userId);
        ctx.channel().writeAndFlush(new TextWebSocketFrame("{\"type\":\"auth_success\"}"));
    }

    private void handleSingleChat(ChannelHandlerContext ctx, JsonNode data) {
        long senderId = data.path("senderId").asLong();
        long receiverId = data.path("receiverId").asLong();
        String content = data.path("content").asText("");
        int messageType = data.path("messageType").asInt(1);
        String deviceId = data.path("deviceId").asText("");

        // 写库
        chatService.sendSingleMessage(senderId, receiverId, content, (byte) messageType, deviceId);

        // 转发给接收方
        Channel receiver = USER_CHANNELS.get(receiverId);
        if (receiver != null && receiver.isActive()) {
            receiver.writeAndFlush(new TextWebSocketFrame(data.toString()));
        }

        // 回显给发送方（可选）
        ctx.channel().writeAndFlush(new TextWebSocketFrame(data.toString()));
    }
    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) {
        Long userId = CHANNEL_USERS.remove(ctx.channel());
        if (userId != null) {
            USER_CHANNELS.remove(userId);
        }
    }
}
