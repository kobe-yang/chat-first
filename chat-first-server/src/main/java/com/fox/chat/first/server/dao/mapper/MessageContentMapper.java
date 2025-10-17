package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.MessageContent;
import org.apache.ibatis.annotations.Param;

public interface MessageContentMapper {
    int insert(MessageContent messageContent);
    MessageContent selectById(@Param("id") Long id);
}

