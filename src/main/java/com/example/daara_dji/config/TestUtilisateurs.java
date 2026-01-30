package com.example.daara_dji.config;

import com.example.daara_dji.model.User;
import com.example.daara_dji.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class TestUtilisateurs {
    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByEmail("admin@daaradji.com").isEmpty()) {
                User admin = User.builder()
                        .email("admin@daaradji.com")
                        .password(passwordEncoder.encode("admin123"))
                        .roles(Set.of(com.example.daara_dji.model.Role.ADMIN))
                        .build();
                userRepository.save(admin);
                System.out.println("Utilisateur Admin créé : admin@daaradji.com / admin123");
            }
        };
    }
}
