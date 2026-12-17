package com.sneha.pricingengine.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.sneha.pricingengine.entity.User;
import com.sneha.pricingengine.repository.UserRepository;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerUser(User user) {

        if (userRepository.existsByUserEmail(user.getUserEmail())) {
            throw new RuntimeException("Email already registered");
        }

        user.setUserPassword(
                passwordEncoder.encode(user.getUserPassword())
        );

        return userRepository.save(user);
    }

   
}
