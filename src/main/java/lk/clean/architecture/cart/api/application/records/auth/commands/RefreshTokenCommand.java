package lk.clean.architecture.cart.api.application.records.auth.commands;

public record RefreshTokenCommand(String rawRefreshToken) {
    public RefreshTokenCommand {
        if (rawRefreshToken == null || rawRefreshToken.isBlank()) {
            throw new IllegalArgumentException("Refresh token cannot be empty");
        }
    }
}