package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.AppUser;
import com.example.industrialmonitoring.dto.AuthRequest;
import com.example.industrialmonitoring.dto.AuthResponse;
import com.example.industrialmonitoring.exception.ResourceNotFoundException;
import com.example.industrialmonitoring.repository.AppUserRepository;
import com.example.industrialmonitoring.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final AppUserRepository appUserRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager,
                       UserDetailsService userDetailsService,
                       AppUserRepository appUserRepository,
                       JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.appUserRepository = appUserRepository;
        this.jwtService = jwtService;
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        AppUser user = appUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + request.getUsername()));

        String token = jwtService.generateToken(userDetails, user.getRole().name());
        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }
}
