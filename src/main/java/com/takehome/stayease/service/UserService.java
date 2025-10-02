package com.takehome.stayease.service;

import com.takehome.stayease.dtos.AuthResponse;
import com.takehome.stayease.dtos.UserLoginRequest;
import com.takehome.stayease.dtos.UserRegisterRequest;

import jakarta.validation.Valid;

public interface UserService {

    AuthResponse registerUser(UserRegisterRequest request);

    AuthResponse loginUser(UserLoginRequest request);
    
}
