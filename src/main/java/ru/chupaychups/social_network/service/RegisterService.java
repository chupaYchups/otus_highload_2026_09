package ru.chupaychups.social_network.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.chupaychups.social_network.domain.User;
import ru.chupaychups.social_network.dto.RegisterRequest;
import ru.chupaychups.social_network.dto.RegisterResponse;
import ru.chupaychups.social_network.repo.UserRepository;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        User user = new User();
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setSecondName(request.secondName());
        user.setBirthdate(request.birthdate());
        user.setBiography(request.biography());
        user.setCity(request.city());

        Long id = userRepository.save(user);
        return new RegisterResponse(String.valueOf(id));
    }
}