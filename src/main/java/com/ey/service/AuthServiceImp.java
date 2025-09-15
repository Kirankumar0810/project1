package com.ey.service;
 
import java.time.LocalDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ey.dto.LoginRequest;
import com.ey.dto.RegisterRequest;
import com.ey.entity.Role;
import com.ey.entity.User;
import com.ey.repository.UserRepo;
import com.ey.security.JwtUtil;
 
@Service
public class AuthServiceImp implements AuthService {
 
    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
 
    public AuthServiceImp(UserRepo userRepository,
                          PasswordEncoder passwordEncoder,
                          AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }
 
    @Override
    public User register(RegisterRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
 
        Role role = "manager".equalsIgnoreCase(req.getRole())
                ? Role.ROLE_MANAGER
                : Role.ROLE_EMPLOYEE;
 
        User u = new User();
        u.setFirstName(req.getFirstName());
        u.setLastName(req.getLastName());
        u.setEmail(req.getEmail());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setRole(Role.valueOf(req.getRole()));
        u.setCreatedAt(LocalDateTime.now());
 
        return userRepository.save(u);
    }
 
    @Override
    public String login(LoginRequest req) {
        
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
 
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
 
       
        return jwtUtil.generateToken(user.getEmail(), user.getRole().name());
    }
}
 