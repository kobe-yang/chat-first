package com.fox.chat.first.server.service.impl;

import com.fox.chat.first.server.api.dto.FriendView;
import com.fox.chat.first.server.dao.entity.Friend;
import com.fox.chat.first.server.dao.entity.User;
import com.fox.chat.first.server.dao.mapper.FriendMapper;
import com.fox.chat.first.server.dao.mapper.UserMapper;
import com.fox.chat.first.server.service.FriendService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class FriendServiceImpl implements FriendService {

    private final FriendMapper friendMapper;
    private final UserMapper userMapper;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public FriendServiceImpl(FriendMapper friendMapper, UserMapper userMapper) {
        this.friendMapper = friendMapper;
        this.userMapper = userMapper;
    }

    @Override
    public List<FriendView> getFriends(Long userId) {
        List<Friend> friends = friendMapper.selectByUserId(userId, (byte) 1);
        return convertToFriendViews(friends);
    }

    @Override
    public List<FriendView> getPendingRequests(Long userId) {
        List<Friend> pending = friendMapper.selectPendingRequests(userId);
        return convertPendingRequestsToViews(pending);
    }

    @Override
    @Transactional
    public boolean sendFriendRequest(Long userId, Long friendId, String remark) {
        if (userId.equals(friendId)) {
            return false; // 不能添加自己为好友
        }

        // 检查是否已经是好友
        Friend existing = friendMapper.selectByUserAndFriend(userId, friendId);
        if (existing != null) {
            return false; // 已经是好友或已发送请求
        }

        // 检查对方是否存在
        User friend = userMapper.selectById(friendId);
        if (friend == null) {
            return false;
        }

        Friend friendRequest = new Friend();
        friendRequest.setUserId(userId);
        friendRequest.setFriendId(friendId);
        friendRequest.setStatus((byte) 0); // 待确认
        friendRequest.setRemark(remark);
        friendRequest.setCreateTime(LocalDateTime.now());
        friendRequest.setUpdateTime(LocalDateTime.now());

        return friendMapper.insert(friendRequest) > 0;
    }

    @Override
    @Transactional
    public boolean acceptFriendRequest(Long userId, Long friendId) {
        Friend request = friendMapper.selectByUserAndFriend(friendId, userId);
        if (request == null || request.getStatus() != 0) {
            return false; // 请求不存在或已处理
        }

        // 更新请求状态为已同意
        friendMapper.updateStatus(friendId, userId, (byte) 1);

        // 检查反向好友关系是否已存在
        Friend existingReverse = friendMapper.selectByUserAndFriend(userId, friendId);
        if (existingReverse == null) {
            // 创建反向好友关系
            Friend reverseFriend = new Friend();
            reverseFriend.setUserId(userId);  // B的ID
            reverseFriend.setFriendId(friendId);  // A的ID
            reverseFriend.setStatus((byte) 1); // 已同意
            reverseFriend.setCreateTime(LocalDateTime.now());
            reverseFriend.setUpdateTime(LocalDateTime.now());
            friendMapper.insert(reverseFriend);
        } else {
            // 如果反向关系已存在，更新状态为已同意
            existingReverse.setStatus((byte) 1);
            existingReverse.setUpdateTime(LocalDateTime.now());
            friendMapper.update(existingReverse);
        }

        return true;
    }

    @Override
    public boolean rejectFriendRequest(Long userId, Long friendId) {
        Friend request = friendMapper.selectByUserAndFriend(friendId, userId);
        if (request == null || request.getStatus() != 0) {
            return false;
        }

        return friendMapper.updateStatus(friendId, userId, (byte) 2) > 0; // 已拒绝
    }

    @Override
    @Transactional
    public boolean deleteFriend(Long userId, Long friendId) {
        // 删除双向好友关系
        int deleted1 = friendMapper.delete(userId, friendId);
        int deleted2 = friendMapper.delete(friendId, userId);
        return deleted1 > 0 || deleted2 > 0;
    }

    @Override
    public boolean updateRemark(Long userId, Long friendId, String remark) {
        Friend friend = friendMapper.selectByUserAndFriend(userId, friendId);
        if (friend == null || friend.getStatus() != 1) {
            return false; // 不是好友关系
        }

        friend.setRemark(remark);
        friend.setUpdateTime(LocalDateTime.now());
        return friendMapper.update(friend) > 0;
    }

    private List<FriendView> convertToFriendViews(List<Friend> friends) {
        List<FriendView> views = new ArrayList<>();
        for (Friend friend : friends) {
            User user = userMapper.selectById(friend.getFriendId());
            if (user != null) {
                FriendView view = new FriendView();
                view.setId(friend.getId());
                view.setFriendId(friend.getFriendId());
                view.setFriendUsername(user.getUsername());
                view.setFriendNickname(user.getNickname());
                view.setFriendAvatar(user.getAvatar());
                view.setRemark(friend.getRemark());
                view.setStatus(friend.getStatus());
                view.setCreateTime(friend.getCreateTime().format(formatter));
                views.add(view);
            }
        }
        return views;
    }

    private List<FriendView> convertPendingRequestsToViews(List<Friend> pendingRequests) {
        List<FriendView> views = new ArrayList<>();
        for (Friend request : pendingRequests) {
            // 对于待处理请求，user_id是发送请求的人，friend_id是接收请求的人
            // 我们需要显示发送请求的人的信息
            User sender = userMapper.selectById(request.getUserId());
            if (sender != null) {
                FriendView view = new FriendView();
                view.setId(request.getId());
                view.setFriendId(request.getUserId()); // 发送请求的人的ID
                view.setFriendUsername(sender.getUsername());
                view.setFriendNickname(sender.getNickname());
                view.setFriendAvatar(sender.getAvatar());
                view.setRemark(request.getRemark());
                view.setStatus(request.getStatus());
                view.setCreateTime(request.getCreateTime().format(formatter));
                views.add(view);
            }
        }
        return views;
    }
}