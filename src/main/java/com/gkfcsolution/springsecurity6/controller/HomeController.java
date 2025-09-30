package com.gkfcsolution.springsecurity6.controller;

import com.gkfcsolution.springsecurity6.entity.Role;
import com.gkfcsolution.springsecurity6.entity.User;
import com.gkfcsolution.springsecurity6.entity.dto.UserModel;
import com.gkfcsolution.springsecurity6.repository.RoleRepository;
import com.gkfcsolution.springsecurity6.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

/**
 * Created on 2025 at 21:58
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 29/09/2025
 * @time 21:58
 */
@RestController
@RequestMapping("api/v1/users")
public class HomeController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public User register(@RequestBody UserModel userModel) {
        Role roleUser = roleRepository.findByName("ROLE_USER").get();
        User user = User.builder()
                .email(userModel.getEmail())
                .password(passwordEncoder.encode(userModel.getPassword()))
                .roles(Set.of(roleUser))
                .build();
        return userRepository.save(user);
    }

    @PostMapping(value = "/login")
    public ResponseEntity<HttpStatus> login(@RequestBody UserModel userModel) throws Exception {
        Authentication authenticationObject;
        try {
            authenticationObject = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userModel.getEmail(), userModel.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authenticationObject);
        } catch (BadCredentialsException e){
            throw new Exception("Invalid Credentials...");
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @GetMapping("/dashboard")
    public String dashboard() {
        return "You are on the dashboard page.";
    }
}
