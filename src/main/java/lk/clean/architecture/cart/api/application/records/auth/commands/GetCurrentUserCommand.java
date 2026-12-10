package lk.clean.architecture.cart.api.application.records.auth.commands;

import java.util.UUID;

public record GetCurrentUserCommand(UUID userId) {
    public GetCurrentUserCommand {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
    }
}