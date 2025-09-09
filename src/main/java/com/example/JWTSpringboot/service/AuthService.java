package com.example.JWTSpringboot.service;

import com.example.JWTSpringboot.DTO.LoginDTO;

public interface AuthService {

	String login(LoginDTO loginDTO);
}
