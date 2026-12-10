package lk.clean.architecture.cart.api.application.records.auth.results;

import java.util.UUID;

public record LoginResult(
        UUID userId,
        String email,
        String accessToken,
        String rawRefreshToken
) {
    public LoginResult{
        if (userId == null) {
            throw new IllegalArgumentException("userId cannot be empty");
        }
        if (email == null || email.trim().isBlank()) {
            throw new IllegalArgumentException("email cannot be empty");
        }
        if (accessToken == null || accessToken.trim().isBlank()) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        if (rawRefreshToken == null || rawRefreshToken.trim().isBlank()) {
            throw new IllegalArgumentException("rawRefreshToken cannot be empty");
        }
    }
}