package com.TMS.service.impl;

import com.TMS.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.TMS.security.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TMS.dto.AuthResponse;
import com.TMS.dto.LoginRequest;
import com.TMS.dto.RegisterRequest;
import com.TMS.entity.Role;
import com.TMS.entity.User;
import com.TMS.repository.UserRepository;
import com.TMS.service.AuthService;


@Service
public class AuthServiceImpl implements AuthService {
	@Autowired
	private AuthenticationManager authenticationManager;
    
	@Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtService jwtService;
    


    @Override
    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if(userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // Password Encryption
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.ROLE_USER);

        userRepository.save(user);

        return new AuthResponse(
                null,
                null,
                "User Registered Successfully"
        );

    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(request.getEmail());

        return new AuthResponse(
                token,
                null,
                "Login Successful"
        );
    }
}