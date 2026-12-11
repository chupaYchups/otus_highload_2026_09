package ru.chupaychups.social_network.dto;

import java.time.LocalDate;

public record UserResponse(
        String id,
        String firstName,
        String secondName,
        LocalDate birthdate,
        String biography,
        String city
) {}