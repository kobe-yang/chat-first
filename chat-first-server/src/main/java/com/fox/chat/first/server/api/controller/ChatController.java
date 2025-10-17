package com.fox.chat.first.server.api.controller;

import com.fox.chat.first.server.api.dto.ApiResponse;
import com.fox.chat.first.server.dao.entity.MessageIndex;
import com.fox.chat.first.server.dao.entity.UserSession;
import com.fox.chat.first.server.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/sessions")
    public ApiResponse<List<UserSession>> sessions(@RequestParam("userId") Long userId) {
        return ApiResponse.ok(chatService.listSessions(userId));
    }

    @GetMapping("/history")
    public ApiResponse<List<MessageIndex>> history(@RequestParam("targetId") Long targetId,
                                                   @RequestParam("targetType") Integer targetType,
                                                   @RequestParam("userId") Long userId,
                                                   @RequestParam(value = "limit", required = false, defaultValue = "50") Integer limit) {
        if (targetType == 1) {
            return ApiResponse.ok(chatService.loadDialogHistory(userId, targetId, limit));
        }
        return ApiResponse.ok(List.of());
    }
}

