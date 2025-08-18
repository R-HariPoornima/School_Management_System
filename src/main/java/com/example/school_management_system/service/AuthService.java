package com.example.school_management_system.service;

import com.example.school_management_system.dto.LoginRequest;
import com.example.school_management_system.dto.LoginResponse;
import com.example.school_management_system.model.Student;
import com.example.school_management_system.repository.StudentRepository;
import com.example.school_management_system.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService { // contains logic for login


    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final StudentRepository studentRepository;

    public LoginResponse login(LoginRequest loginRequest) { //find the user in db with their username
        Student student = studentRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));



        if (!passwordEncoder.matches(loginRequest.getPassword(), student.getPassword())) { //checks with the password sent by the user matches the password in the db
            throw new BadCredentialsException("passwords do not match.cannot generate tokens");

        }
        String accessToken = jwtUtil.generateAccessToken(student.getUsername()); //generates access and refresh tokens with username
        String refreshToken = jwtUtil.generateRefreshToken(student.getUsername());

        return LoginResponse.builder()//creates builder for login response
                .accessToken(accessToken)//access token
                .refreshToken(refreshToken) //refresh token
                .tokenType("Bearer")//token type
                .username(student.getUsername()) //gets username from db
                .build();//gathers all these objects and outputs as a single instance


    }
}



