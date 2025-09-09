package com.example.JWTSpringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class JwtSpringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtSpringbootApplication.class, args);
//	    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//	    String encoded = encoder.encode("user");
//	    System.out.println(encoded);
	}

}
