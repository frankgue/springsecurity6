package com.gkfcsolution.springsecurity6.config;

import com.gkfcsolution.springsecurity6.entity.Role;
import com.gkfcsolution.springsecurity6.entity.User;
import com.gkfcsolution.springsecurity6.repository.RoleRepository;
import com.gkfcsolution.springsecurity6.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

/**
 * Created on 2025 at 12:47
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 30/09/2025
 * @time 12:47
 */
@Configuration
public class DataInitializer    {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, RoleRepository roleRepository) {
        return args -> {
            // Création des rôles
            Role adminRole = roleRepository.save(Role.builder().name("ROLE_ADMIN").build());
            Role userRole = roleRepository.save(Role.builder().name("ROLE_USER").build());

            // Création des utilisateurs
            User admin = User.builder()
                    .email("admin@gkfcsolution.com")
                    .password(passwordEncoder.encode("admin123")) // ⚠️ tu peux encoder avec BCrypt si Spring Security
                    .roles(Set.of(adminRole, userRole))
                    .build();

            User user = User.builder()
                    .email("user@gkfcsolution.com")
                    .password(passwordEncoder.encode("user123"))
                    .roles(Set.of(userRole))
                    .build();

            userRepository.save(admin);
            userRepository.save(user);
        };
    }
}
