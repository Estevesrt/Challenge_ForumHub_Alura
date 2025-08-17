package com.example.forumhub.web.controller;

import com.example.forumhub.repository.UserRepository;
import com.example.forumhub.service.TokenService;
import com.example.forumhub.web.dto.AuthDTO;
import com.example.forumhub.web.dto.TokenDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthenticationManager authManager;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    public AuthController(AuthenticationManager authManager, TokenService tokenService, PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.authManager = authManager;
        this.tokenService = tokenService;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid AuthDTO dto) {
        var authToken = new UsernamePasswordAuthenticationToken(dto.username(), dto.password());
        authManager.authenticate(authToken);
        String token = tokenService.gerarToken(dto.username());
        return ResponseEntity.ok(new TokenDTO(token, "Bearer"));
    }

    // endpoint opcional para cadastrar usuário de teste (poderia ser removido em produção)
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody @Valid AuthDTO dto) {
        if (userRepository.findByUsername(dto.username()).isPresent()) {
            return ResponseEntity.badRequest().body("Usuário já existe");
        }
        var user = new com.example.forumhub.domain.entity.User();
        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode((CharSequence) dto.password()));
        userRepository.save(user);
        return ResponseEntity.ok().build();
    }
}
