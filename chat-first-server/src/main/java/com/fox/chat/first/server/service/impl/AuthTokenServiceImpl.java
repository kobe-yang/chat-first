package com.fox.chat.first.server.service.impl;

import com.fox.chat.first.server.service.AuthTokenService;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthTokenServiceImpl implements AuthTokenService {
    private final Map<Long, String> tokens = new ConcurrentHashMap<>();

    @Override
    public void storeToken(Long userId, String token) {
        if (userId != null && token != null) {
            tokens.put(userId, token);
        }
    }

    @Override
    public boolean validate(Long userId, String token) {
        if (userId == null || token == null) return false;
        return token.equals(tokens.get(userId));
    }

    @Override
    public void revoke(Long userId) {
        tokens.remove(userId);
    }
}

