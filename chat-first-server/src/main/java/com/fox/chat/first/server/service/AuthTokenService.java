package com.fox.chat.first.server.service;

public interface AuthTokenService {
    void storeToken(Long userId, String token);
    boolean validate(Long userId, String token);
    void revoke(Long userId);
}

