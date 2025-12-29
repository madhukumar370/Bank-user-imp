package com.bank.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bank.user.dto.*;
import com.bank.user.entity.User;
import com.bank.user.exception.*;
import com.bank.user.repository.UserRepository;
import com.bank.user.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository repository, PasswordEncoder encoder, JwtUtil jwtUtil) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void register(RegisterRequest request) {
        if (repository.existsByUsername(request.username)) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        User user = new User();
        user.setUsername(request.username);
        user.setEmail(request.email);
        user.setPassword(encoder.encode(request.password));

        repository.save(user);
    }

    @Override
    public String login(LoginRequest request) {
        User user = repository.findByUsername(request.username)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if (!encoder.matches(request.password, user.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }

    @Override
    public UserProfileResponse getProfile(String username) {
        User user = repository.findByUsername(username).orElseThrow();

        UserProfileResponse response = new UserProfileResponse();
        response.username = user.getUsername();
        response.email = user.getEmail();
        response.role = user.getRole();

        return response;
    }
}
