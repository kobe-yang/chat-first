package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.UserSession;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserSessionMapper {
    int upsert(UserSession session);
    int resetUnread(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("targetType") Byte targetType);
    int incrUnread(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("targetType") Byte targetType, @Param("delta") int delta);
    List<UserSession> selectByUserId(@Param("userId") Long userId);
}

