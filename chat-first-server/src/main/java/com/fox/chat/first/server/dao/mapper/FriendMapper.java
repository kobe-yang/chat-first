package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.Friend;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface FriendMapper {
    int insert(Friend friend);
    int update(Friend friend);
    int delete(@Param("userId") Long userId, @Param("friendId") Long friendId);
    Friend selectByUserAndFriend(@Param("userId") Long userId, @Param("friendId") Long friendId);
    List<Friend> selectByUserId(@Param("userId") Long userId, @Param("status") Byte status);
    List<Friend> selectPendingRequests(@Param("friendId") Long friendId);
    int updateStatus(@Param("userId") Long userId, @Param("friendId") Long friendId, @Param("status") Byte status);
}