package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.AuthResponse;
import com.ey.dto.LoginRequest;
import com.ey.dto.RegisterRequest;
import com.ey.entity.User;
import com.ey.service.AuthServiceImp;

@RestController
@RequestMapping("/auth")

public class AuthController {

	@Autowired
	private  AuthServiceImp authService;
	
	@PostMapping("/register")
	public ResponseEntity<User> register(@RequestBody RegisterRequest request){
	User k=authService.register(request);
	return ResponseEntity.status(HttpStatus.CREATED).body(k);
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request)
	{
		String token=authService.login(request);
		return ResponseEntity.ok(new AuthResponse(token));
	}
}
