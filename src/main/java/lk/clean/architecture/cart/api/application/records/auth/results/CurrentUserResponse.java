package lk.clean.architecture.cart.api.application.records.auth.results;

import java.util.UUID;

public record CurrentUserResponse(
        UUID userId,
        String email
) {
    public CurrentUserResponse {
        if (userId == null) {
            throw new IllegalArgumentException("userId cannot be empty");
        }
        if(email == null || email.trim().isBlank()){
            throw new IllegalArgumentException("email cannot be blank");
        }
    }
}