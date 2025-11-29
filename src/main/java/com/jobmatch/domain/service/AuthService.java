package com.jobmatch.domain.service;

import com.jobmatch.domain.entity.Role;
import com.jobmatch.domain.entity.User;
import com.jobmatch.domain.enums.RoleName;
import com.jobmatch.domain.repository.RoleRepository;
import com.jobmatch.domain.repository.UserRepository;
import com.jobmatch.security.JwtTokenProvider;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public User register(String name, String email, String password, RoleName roleName) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email já está em uso");
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado: " + roleName));

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRoles(Set.of(role));

        return userRepository.save(user);
    }

    public String login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Senha inválida");
        }

        // Converter roles do usuário para GrantedAuthority
        var authorities = user.getRoles().stream()
                .map(r -> new SimpleGrantedAuthority(r.getName().name()))
                .toList();

        // Gerar o token com email + authorities
        return jwtTokenProvider.generateToken(user.getEmail(), authorities);
    }
}
