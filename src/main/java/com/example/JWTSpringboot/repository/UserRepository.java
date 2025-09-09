package com.example.JWTSpringboot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JWTSpringboot.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	Optional<User> findByUsernameOrEmail(String username, String email);
}
