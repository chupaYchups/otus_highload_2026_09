package ru.chupaychups.social_network.domain;

import lombok.Data;
import java.time.LocalDate;

@Data
public class User {
    private Long id;
    private String login;          // не используется для входа, оставлено на будущее
    private String passwordHash;
    private String firstName;
    private String secondName;
    private LocalDate birthdate;
    private String biography;
    private String city;
}