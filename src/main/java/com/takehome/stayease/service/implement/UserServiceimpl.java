package com.takehome.stayease.service.implement;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.*;
import com.takehome.stayease.dtos.AuthResponse;
import com.takehome.stayease.dtos.UserLoginRequest;
import com.takehome.stayease.dtos.UserRegisterRequest;
import com.takehome.stayease.entities.Role;
import com.takehome.stayease.entities.User;
import com.takehome.stayease.exceptions.ResourceNotFoundException;
import com.takehome.stayease.service.UserService;
import com.takehome.stayease.repositories.*;
import com.takehome.stayease.security.JwtService;

@Service
@RequiredArgsConstructor
public class UserServiceimpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
    
    private final JwtService jwtService;

    @Override
    public AuthResponse registerUser(UserRegisterRequest request) 
    {
        //email id should not exist
        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new IllegalArgumentException("Email id already Exists");
        }

        //encode the password;

        String encodedPassword=passwordEncoder.encode(request.getPassword());

        //build the use entity object
        User user = User.builder()
                        .email(request.getEmail())
                        .password(encodedPassword)
                        .firstName(request.getFirstName())
                        .lastName(request.getLastName())
                        .role(request.getRole() == null || request.getRole().isBlank()
                                ? Role.USER
                                : Role.valueOf(request.getRole().toUpperCase()))
                        .build();

        //save in the repo
        userRepository.save(user);

        //create the jwt token

        String token = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(token)
                .build();     
    }

    @Override
    public AuthResponse loginUser(UserLoginRequest request) {
        // TODO Auto-generated method stub

        //if email id exist
        User user= userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new ResourceNotFoundException("Email id not found"));

        //if password matches

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new ResourceNotFoundException("Password doesn't match");
        }

        //generate the token

        String token = jwtService.generateToken(user);

        return AuthResponse.builder().token(token).build();

    }
    
}
