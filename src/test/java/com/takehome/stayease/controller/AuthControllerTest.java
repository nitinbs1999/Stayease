package com.takehome.stayease.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.takehome.stayease.dtos.AuthResponse;
import com.takehome.stayease.dtos.UserLoginRequest;
import com.takehome.stayease.dtos.UserRegisterRequest;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    // ✅ Positive Test: Register User
    @Test
    void registerUser_success() throws Exception {
        UserRegisterRequest request = new UserRegisterRequest();
        request.setEmail("test@example.com");
        request.setPassword("Password123");
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setRole("USER");

        AuthResponse mockResponse = AuthResponse.builder()
                .token("mock-jwt-token")
                .build();

        Mockito.when(userService.registerUser(any(UserRegisterRequest.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mock-jwt-token"));
    }

    // ✅ Positive Test: Login User
    @Test
    void loginUser_success() throws Exception {
        UserLoginRequest request = new UserLoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("Password123");

        AuthResponse mockResponse = AuthResponse.builder()
                .token("mock-login-token")
                .build();

        Mockito.when(userService.loginUser(any(UserLoginRequest.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/api/users/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("mock-login-token"));
    }

    // ❌ Negative Test: Register with existing email
    @Test
    void registerUser_emailAlreadyExists() throws Exception {
        UserRegisterRequest request = new UserRegisterRequest();
        request.setEmail("duplicate@example.com");
        request.setPassword("Password123");
        request.setFirstName("Jane");
        request.setLastName("Doe");

        Mockito.when(userService.registerUser(any(UserRegisterRequest.class)))
                .thenThrow(new IllegalArgumentException("Email id already Exists"));

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Email id already Exists"));
    }

    // ❌ Negative Test: Login with wrong email
    @Test
    void loginUser_emailNotFound() throws Exception {
        UserLoginRequest request = new UserLoginRequest();
        request.setEmail("notfound@example.com");
        request.setPassword("Password123");

        Mockito.when(userService.loginUser(any(UserLoginRequest.class)))
                .thenThrow(new ResourceNotFoundException("Email id not found"));

        mockMvc.perform(post("/api/users/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Email id not found"));
    }

    // ❌ Negative Test: Login with wrong password
    @Test
    void loginUser_wrongPassword() throws Exception {
        UserLoginRequest request = new UserLoginRequest();
        request.setEmail("test@example.com");
        request.setPassword("WrongPassword");

        Mockito.when(userService.loginUser(any(UserLoginRequest.class)))
                .thenThrow(new ResourceNotFoundException("Password doesn't match"));

        mockMvc.perform(post("/api/users/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Password doesn't match"));
    }
}
