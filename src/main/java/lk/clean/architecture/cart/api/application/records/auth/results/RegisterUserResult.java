package lk.clean.architecture.cart.api.application.records.auth.results;

import java.util.UUID;

public record RegisterUserResult(
        UUID userId,
        String email,
        boolean active
) {
    public RegisterUserResult {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
    }
}
