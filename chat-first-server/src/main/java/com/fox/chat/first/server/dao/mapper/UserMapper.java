package com.fox.chat.first.server.dao.mapper;

import com.fox.chat.first.server.dao.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    int insert(User user);
    int update(User user);
    int deleteById(@Param("id") Long id);
    User selectById(@Param("id") Long id);
    User selectByUsername(@Param("username") String username);
    List<User> selectAll();
}

