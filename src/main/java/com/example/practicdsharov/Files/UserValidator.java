package com.example.practicdsharov.Files;

import java.time.LocalDate;

public final class UserValidator {

    public static String validate(String firstName, String lastName, String email, LocalDate birthDate) {

        if (firstName == null || firstName.trim().isBlank()) {
            return "The name cannot be empty";
        }

        if (lastName == null || lastName.trim().isBlank()) {
            return "The surname cannot be empty";
        }

        if (email == null || email.trim().isBlank()) {
            return "Email cannot be empty";
        }

        if (birthDate == null) {
            return "You must select your date of birth";
        }

        if (birthDate.isAfter(LocalDate.now())) {
            return "The date of birth cannot be later than today.";
        }

        return null; // Valid
    }
}