package com.example.experiment7.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.experiment7.entity.AppUser;
import com.example.experiment7.entity.Role;
import com.example.experiment7.repository.UserRepository;

@Configuration
public class DataInitializer {
	@Bean
	CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (!userRepository.existsByUsername("user1")) {
				userRepository.save(new AppUser("user1", passwordEncoder.encode("user123"), Role.ROLE_USER));
			}
			if (!userRepository.existsByUsername("admin1")) {
				userRepository.save(new AppUser("admin1", passwordEncoder.encode("admin123"), Role.ROLE_ADMIN));
			}
		};
	}
}
