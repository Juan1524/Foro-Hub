package com.forohub.controller;

import com.forohub.config.JwtService;
import com.forohub.domain.user.User;
import com.forohub.dto.AuthRequest;
import com.forohub.dto.RegisterRequest;
import com.forohub.dto.TokenResponse;
import com.forohub.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwt;

    public AuthController(UserRepository users, PasswordEncoder encoder, AuthenticationManager authManager, JwtService jwt){
        this.users = users; this.encoder = encoder; this.authManager = authManager; this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<TokenResponse> register(@RequestBody @Valid RegisterRequest req){
        if(users.existsByUsername(req.username)) return ResponseEntity.badRequest().build();
        User u = new User();
        u.setUsername(req.username);
        u.setPassword(encoder.encode(req.password));
        users.save(u);
        String token = jwt.generateToken(u.getUsername());
        return ResponseEntity.ok(new TokenResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody @Valid AuthRequest req){
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username, req.password));
        String token = jwt.generateToken(req.username);
        return ResponseEntity.ok(new TokenResponse(token));
    }
}
