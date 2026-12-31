package ru.chupaychups.social_network.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.chupaychups.social_network.dto.RegisterRequest;
import ru.chupaychups.social_network.dto.RegisterResponse;
import ru.chupaychups.social_network.dto.UserResponse;
import ru.chupaychups.social_network.service.RegisterService;
import ru.chupaychups.social_network.service.UserNotFoundException;
import ru.chupaychups.social_network.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final RegisterService registerService;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(registerService.register(request));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable String id) {
        Long userId;
        try {
            userId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            throw new UserNotFoundException(id);
        }
        return ResponseEntity.ok(userService.getById(userId));
    }

    @GetMapping("/search")
    public List<UserResponse> search(
            @RequestParam("first_name") String firstName,
            @RequestParam("last_name") String lastName
    ) {
        return userService.search(firstName, lastName);
    }
}