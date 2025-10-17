package com.fox.chat.first.server.service.impl;

import com.fox.chat.first.server.api.dto.UserView;
import com.fox.chat.first.server.dao.entity.User;
import com.fox.chat.first.server.dao.mapper.UserMapper;
import com.fox.chat.first.server.service.AuthService;
import com.fox.chat.first.server.service.AuthTokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final AuthTokenService authTokenService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Value("${app.jwt.secret:dev}")
    private String jwtSecret;

    public AuthServiceImpl(UserMapper userMapper, AuthTokenService authTokenService) {
        this.userMapper = userMapper;
        this.authTokenService = authTokenService;
    }

    @Override
    public UserView register(String username, String password, String nickname) {
        User exists = userMapper.selectByUsername(username);
        if (exists != null) {
            throw new IllegalArgumentException("用户名已存在");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setNickname(nickname);
        user.setStatus((byte)1);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);

        String token = generateToken(user);
        authTokenService.storeToken(user.getId(), token);
        return toView(user, token);
    }

    @Override
    public UserView login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }
        user.setLastLoginTime(LocalDateTime.now());
        userMapper.update(user);
        String token = generateToken(user);
        authTokenService.storeToken(user.getId(), token);
        return toView(user, token);
    }

    private UserView toView(User user, String token) {
        UserView view = new UserView();
        view.setId(user.getId());
        view.setUsername(user.getUsername());
        view.setNickname(user.getNickname());
        view.setAvatar(user.getAvatar());
        view.setToken(token);
        return view;
    }

    private String generateToken(User user) {
        // 简单占位token，前端只需要存储用作演示。如需JWT可接入jjwt。
        return user.getId() + ":" + System.currentTimeMillis();
    }
}

