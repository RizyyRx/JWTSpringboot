package com.example.JWTSpringboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JWTSpringboot.DTO.JwtAuthResponse;
import com.example.JWTSpringboot.DTO.LoginDTO;
import com.example.JWTSpringboot.service.AuthService;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@RestController
@RequestMapping("api/auth")
public class AuthController {

    private AuthService authService;
    
    
    
    // Build Login REST API
    @PostMapping("/login")
    public ResponseEntity<JwtAuthResponse> login(@RequestBody LoginDTO loginDto){
        String token = authService.login(loginDto);
 
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setAccessToken(token);
 
        return new ResponseEntity<>(jwtAuthResponse, HttpStatus.OK);
    }
}
