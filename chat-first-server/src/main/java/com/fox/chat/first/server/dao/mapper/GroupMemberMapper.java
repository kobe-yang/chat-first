package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.GroupMember;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface GroupMemberMapper {
    int insert(GroupMember groupMember);
    int delete(@Param("groupId") Long groupId, @Param("userId") Long userId);
    List<GroupMember> selectByGroupId(@Param("groupId") Long groupId);
}

