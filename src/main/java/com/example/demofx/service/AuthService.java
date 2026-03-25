package com.example.demofx.service;

import com.example.demofx.factory.AuthStrategyFactory;
import com.example.demofx.model.AuthResult;
import com.example.demofx.model.Role;
import com.example.demofx.model.User;
import com.example.demofx.repository.UserRepository;
import com.example.demofx.strategy.AuthenticationStrategy;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

public class AuthService {
    private final UserRepository userRepository;
    private User authenticatedUser;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResult register(String fullName, String email, String username, String password, String rawRole) {
        if (isBlank(fullName) || isBlank(email) || isBlank(username) || isBlank(password)) {
            return AuthResult.failure("Completa todos los campos del registro");
        }
        if (!email.contains("@")) {
            return AuthResult.failure("El correo debe tener un formato valido");
        }
        if (password.length() < 6) {
            return AuthResult.failure("La contrasena debe tener al menos 6 caracteres");
        }
        if (userRepository.findByUsername(username.trim()).isPresent()
                || userRepository.findByEmail(email.trim().toLowerCase()).isPresent()) {
            return AuthResult.failure("El usuario o correo ya existe");
        }

        User user = new User.Builder()
                .fullName(fullName.trim())
                .email(email.trim().toLowerCase())
                .username(username.trim())
                .passwordHash(encode(password))
                .role(Role.from(rawRole))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);
        return AuthResult.success("Registro exitoso para " + user.getFullName(), user);
    }

    public AuthResult login(String identifier, String password) {
        if (isBlank(identifier) || isBlank(password)) {
            return AuthResult.failure("Ingresa usuario/correo y contrasena");
        }

        AuthenticationStrategy strategy = AuthStrategyFactory.create(identifier.trim());
        Optional<User> candidate = strategy.findUser(userRepository, identifier.trim());

        if (candidate.isEmpty()) {
            return AuthResult.failure("No existe una cuenta asociada");
        }
        if (!candidate.get().getPasswordHash().equals(encode(password))) {
            return AuthResult.failure("Credenciales invalidas");
        }

        authenticatedUser = candidate.get();
        return AuthResult.success("Bienvenido, " + authenticatedUser.getFullName(), authenticatedUser);
    }
    public User getCurrentUser() {return authenticatedUser;}

    public void logout() {
        authenticatedUser = null;
    }

    public List<User> getRegisteredUsers() {
        return userRepository.findAll();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private String encode(String password) {
        return Base64.getEncoder().encodeToString(password.getBytes(StandardCharsets.UTF_8));
    }
}
