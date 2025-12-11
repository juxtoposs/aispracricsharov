package com.example.practicdsharov.Files;

public final class LoginValidator {

    public ValidationResult validateUserID(String userID) {
        if (userID == null || userID.trim().isEmpty()) {
            return new ValidationResult(
                false,
                "You must enter a username"
            );
        }
        return new ValidationResult(true, null);
    }

    public ValidationResult validatePassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return new ValidationResult(false, "You must enter a password");
        }
        return new ValidationResult(true, null);
    }
}
