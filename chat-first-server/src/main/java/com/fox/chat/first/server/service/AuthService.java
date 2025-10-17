package com.fox.chat.first.server.service;

import com.fox.chat.first.server.api.dto.UserView;

public interface AuthService {
    UserView register(String username, String password, String nickname);
    UserView login(String username, String password);
}

