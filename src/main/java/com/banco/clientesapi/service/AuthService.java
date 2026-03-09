package com.banco.clientesapi.service;

import org.springframework.stereotype.Service;
import com.banco.clientesapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.banco.clientesapi.model.User;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public void register(String email, String password) {

        // 🔥 Normalizamos el email
        String normalizedEmail = email.trim().toLowerCase();

        System.out.println("Register - Email recibido: " + email);
        System.out.println("Register - Email normalizado: " + normalizedEmail);

        if (userRepository.findByEmail(normalizedEmail).isPresent()) {
            throw new RuntimeException("Usuario ya existe");
        }

        User user = new User();
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);

        System.out.println("Usuario guardado correctamente");
    }

    public String login(String email, String password) {

        // 🔥 Normalizamos el email
        String normalizedEmail = email.trim().toLowerCase();

        System.out.println("Login - Email recibido: " + email);
        System.out.println("Login - Email normalizado: " + normalizedEmail);

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    System.out.println("Usuario NO encontrado en BD");
                    return new RuntimeException("Usuario no encontrado");
                });

        System.out.println("Usuario encontrado en BD");

        if (!passwordEncoder.matches(password, user.getPassword())) {
            System.out.println("Password incorrecto");
            throw new RuntimeException("Credenciales inválidas");
        }

        System.out.println("Login correcto, generando JWT");

        return jwtService.generateToken(normalizedEmail);
    }
}