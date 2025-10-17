package com.fox.chat.first.server.service;

import com.fox.chat.first.server.dao.entity.MessageContent;
import com.fox.chat.first.server.dao.entity.MessageIndex;
import com.fox.chat.first.server.dao.entity.UserSession;

import java.util.List;

public interface ChatService {
    MessageIndex sendSingleMessage(Long senderId, Long receiverId, String content, Byte messageType, String deviceId);
    List<MessageIndex> loadDialogHistory(Long userA, Long userB, int limit);
    List<UserSession> listSessions(Long userId);
}

