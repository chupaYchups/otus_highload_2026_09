package ru.chupaychups.social_network.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RegisterResponse(@JsonProperty("user_id") String userId) {}