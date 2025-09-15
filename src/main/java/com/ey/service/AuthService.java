package com.ey.service;
 
import com.ey.dto.LoginRequest;
import com.ey.dto.RegisterRequest;
import com.ey.entity.User;
 
public interface AuthService {
    User register(RegisterRequest request);
    String login(LoginRequest request);
}
 