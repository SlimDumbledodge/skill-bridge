package com.skillbridge.service;

import com.skillbridge.entity.User;
import com.skillbridge.repository.UsersRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UsersRepository userRepo;
    private final AuthenticationManager authManager;
    private final JWTService jwtService;

    public UserService(UsersRepository userRepo, AuthenticationManager authManager, JWTService jwtService) {
        this.userRepo = userRepo;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }
    public User register(User user) {
        return userRepo.save(user);
    }

    public String verifyUser(User user) {
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
        if(authentication.isAuthenticated()) {
            return jwtService.generateToken(user.getEmail());
        }

        throw new UsernameNotFoundException("User not found");
    }
}
