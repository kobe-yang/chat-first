package com.fox.chat.first.server.api.controller;

import com.fox.chat.first.server.api.dto.ApiResponse;
import com.fox.chat.first.server.api.dto.UserView;
import com.fox.chat.first.server.dao.entity.User;
import com.fox.chat.first.server.dao.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserMapper userMapper;

    public UserController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping("/search")
    public ApiResponse<List<UserView>> searchUsers(@RequestParam("keyword") String keyword,
                                                   @RequestParam(value = "limit", defaultValue = "10") Integer limit) {
        List<User> users = userMapper.selectAll();
        
        // Simple search by username or nickname
        List<UserView> results = users.stream()
            .filter(user -> user.getUsername().contains(keyword) || 
                           (user.getNickname() != null && user.getNickname().contains(keyword)))
            .limit(limit)
            .map(this::toUserView)
            .collect(Collectors.toList());
            
        return ApiResponse.ok(results);
    }

    private UserView toUserView(User user) {
        UserView view = new UserView();
        view.setId(user.getId());
        view.setUsername(user.getUsername());
        view.setNickname(user.getNickname());
        view.setAvatar(user.getAvatar());
        return view;
    }
}