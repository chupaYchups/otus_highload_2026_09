package ru.chupaychups.social_network.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record RegisterRequest(
        @JsonProperty("first_name") @NotBlank String firstName,
        @JsonProperty("second_name") @NotBlank String secondName,
        @NotNull LocalDate birthdate,
        String biography,
        String city,
        @NotBlank String password
) {}