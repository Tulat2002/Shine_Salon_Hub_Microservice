package com.devanktu.service;

import com.devanktu.domain.AuthResponse;
import com.devanktu.domain.SignupDto;

public interface AuthService {

    AuthResponse login(String username, String password) throws Exception;

    AuthResponse signup(SignupDto req) throws Exception;

    AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception;

}
