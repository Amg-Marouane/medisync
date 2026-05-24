package com.medisync.auth;

import com.medisync.auth.dto.AuthResponse;
import com.medisync.auth.dto.LoginRequest;
import com.medisync.auth.dto.RegisterRequest;
import com.medisync.security.JwtService;
import com.medisync.security.SecurityUser;
import com.medisync.user.User;
import com.medisync.user.UserRepository;
import com.medisync.user.UserSummary;
import java.util.Set;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class
AuthService {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UserRepository users,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService
    ) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (users.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        User user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email().toLowerCase());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRoles(Set.of(request.role()));
        User saved = users.save(user);
        String token = jwtService.generateToken(new SecurityUser(saved));
        return new AuthResponse(token, UserSummary.from(saved));
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email().toLowerCase(), request.password())
        );
        User user = users.findByEmail(request.email().toLowerCase()).orElseThrow();
        String token = jwtService.generateToken(new SecurityUser(user));
        return new AuthResponse(token, UserSummary.from(user));
    }
}
