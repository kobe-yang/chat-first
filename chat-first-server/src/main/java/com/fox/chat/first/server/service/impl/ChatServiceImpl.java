package com.fox.chat.first.server.service.impl;

import com.fox.chat.first.server.dao.entity.MessageContent;
import com.fox.chat.first.server.dao.entity.MessageIndex;
import com.fox.chat.first.server.dao.entity.UserSession;
import com.fox.chat.first.server.dao.mapper.MessageContentMapper;
import com.fox.chat.first.server.dao.mapper.MessageIndexMapper;
import com.fox.chat.first.server.dao.mapper.UserSessionMapper;
import com.fox.chat.first.server.service.ChatService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private final MessageContentMapper contentMapper;
    private final MessageIndexMapper indexMapper;
    private final UserSessionMapper sessionMapper;

    public ChatServiceImpl(MessageContentMapper contentMapper,
                           MessageIndexMapper indexMapper,
                           UserSessionMapper sessionMapper) {
        this.contentMapper = contentMapper;
        this.indexMapper = indexMapper;
        this.sessionMapper = sessionMapper;
    }

    @Override
    @Transactional
    public MessageIndex sendSingleMessage(Long senderId, Long receiverId, String content, Byte messageType, String deviceId) {
        MessageContent mc = new MessageContent();
        mc.setContent(content);
        mc.setMessageType(messageType);
        mc.setCreateTime(LocalDateTime.now());
        contentMapper.insert(mc);

        MessageIndex mi = new MessageIndex();
        mi.setSenderId(senderId);
        mi.setReceiverId(receiverId);
        mi.setReceiverType((byte)1);
        mi.setMessageId(mc.getId());
        mi.setIsRead((byte)0);
        mi.setDeviceId(deviceId);
        mi.setCreateTime(LocalDateTime.now());
        indexMapper.insert(mi);

        // update sessions
        UserSession s1 = new UserSession();
        s1.setUserId(senderId);
        s1.setTargetId(receiverId);
        s1.setTargetType((byte)1);
        s1.setUnreadCount(0);
        s1.setLastMessageId(mi.getId());
        s1.setUpdateTime(LocalDateTime.now());
        sessionMapper.upsert(s1);

        UserSession s2 = new UserSession();
        s2.setUserId(receiverId);
        s2.setTargetId(senderId);
        s2.setTargetType((byte)1);
        s2.setUnreadCount(1);
        s2.setLastMessageId(mi.getId());
        s2.setUpdateTime(LocalDateTime.now());
        sessionMapper.upsert(s2);

        return mi;
    }

    @Override
    public List<MessageIndex> loadDialogHistory(Long userA, Long userB, int limit) {
        return indexMapper.selectDialogHistory(userA, userB, limit);
    }

    @Override
    public List<UserSession> listSessions(Long userId) {
        return sessionMapper.selectByUserId(userId);
    }
}

