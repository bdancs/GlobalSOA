package com.jobmatch.web.controller;

import com.jobmatch.domain.dto.LoginDTO;
import com.jobmatch.domain.dto.RegisterDTO;
import com.jobmatch.domain.entity.User;
import com.jobmatch.domain.enums.RoleName;
import com.jobmatch.domain.service.AuthService;
import com.jobmatch.web.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> register(@Valid @RequestBody RegisterDTO dto) {

        // Role padrão para novos usuários é CANDIDATE
        RoleName role = (dto.getRole() != null) ? dto.getRole() : RoleName.ROLE_CANDIDATE;

        User user = auth.register(dto.getName(), dto.getEmail(), dto.getPassword(), role);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "Usuário registrado com sucesso", user.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Object>> login(@Valid @RequestBody LoginDTO dto) {

        String token = auth.login(dto.getEmail(), dto.getPassword());

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Login realizado com sucesso", token)
        );
    }
}
