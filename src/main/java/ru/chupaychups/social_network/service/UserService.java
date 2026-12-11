package ru.chupaychups.social_network.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.chupaychups.social_network.domain.User;
import ru.chupaychups.social_network.dto.UserResponse;
import ru.chupaychups.social_network.repo.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(String.valueOf(id)));
        return toResponse(user);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                String.valueOf(user.getId()),
                user.getFirstName(),
                user.getSecondName(),
                user.getBirthdate(),
                user.getBiography(),
                user.getCity()
        );
    }
}