package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.MessageIndex;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MessageIndexMapper {
    int insert(MessageIndex messageIndex);
    List<MessageIndex> selectByReceiver(@Param("receiverId") Long receiverId,
                                        @Param("receiverType") Byte receiverType,
                                        @Param("isRead") Byte isRead);
    int markRead(@Param("id") Long id);
    List<MessageIndex> selectDialogHistory(@Param("userA") Long userA, @Param("userB") Long userB, @Param("limit") int limit);
}

