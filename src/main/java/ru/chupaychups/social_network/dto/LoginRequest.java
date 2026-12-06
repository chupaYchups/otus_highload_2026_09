package ru.chupaychups.social_network.dto;

import jakarta.validation.constraints.NotBlank;

public record   LoginRequest(
        @NotBlank String id,
        @NotBlank String password
) {}