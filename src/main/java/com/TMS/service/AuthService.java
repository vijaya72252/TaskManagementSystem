package com.TMS.service;

import com.TMS.dto.AuthResponse;
import com.TMS.dto.LoginRequest;
import com.TMS.dto.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}