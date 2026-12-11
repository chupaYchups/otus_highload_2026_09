package ru.chupaychups.social_network.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.chupaychups.social_network.domain.User;
import ru.chupaychups.social_network.dto.LoginRequest;
import ru.chupaychups.social_network.dto.LoginResponse;
import ru.chupaychups.social_network.repo.UserRepository;
import ru.chupaychups.social_network.security.JwtService;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request) {
        Long id;
        try {
            id = Long.parseLong(request.id());
        } catch (NumberFormatException e) {
            throw new UserNotFoundException(request.id());
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(request.id()));

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Неверный пароль");
        }

        String token = jwtService.generateToken(String.valueOf(user.getId()));
        return new LoginResponse(token);
    }
}