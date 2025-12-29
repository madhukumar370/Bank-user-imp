package com.bank.user.service;

import com.bank.user.dto.*;

public interface UserService {
    void register(RegisterRequest request);
    String login(LoginRequest request);
    UserProfileResponse getProfile(String username);
}
