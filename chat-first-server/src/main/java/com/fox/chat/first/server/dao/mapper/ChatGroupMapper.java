package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.ChatGroup;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ChatGroupMapper {
    int insert(ChatGroup chatGroup);
    int update(ChatGroup chatGroup);
    ChatGroup selectById(@Param("id") Long id);
    List<ChatGroup> selectAll();
}

