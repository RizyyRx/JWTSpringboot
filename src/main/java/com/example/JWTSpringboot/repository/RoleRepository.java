package com.example.JWTSpringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JWTSpringboot.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{

	Role findByName(String name);
}
