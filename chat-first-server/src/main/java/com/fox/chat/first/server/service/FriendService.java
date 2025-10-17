package com.fox.chat.first.server.service;

import com.fox.chat.first.server.api.dto.FriendView;

import java.util.List;

public interface FriendService {
    List<FriendView> getFriends(Long userId);
    List<FriendView> getPendingRequests(Long userId);
    boolean sendFriendRequest(Long userId, Long friendId, String remark);
    boolean acceptFriendRequest(Long userId, Long friendId);
    boolean rejectFriendRequest(Long userId, Long friendId);
    boolean deleteFriend(Long userId, Long friendId);
    boolean updateRemark(Long userId, Long friendId, String remark);
}