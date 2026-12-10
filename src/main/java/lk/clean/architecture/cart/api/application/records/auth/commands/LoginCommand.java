package lk.clean.architecture.cart.api.application.records.auth.commands;

public record LoginCommand(
        String email,
        String rawPassword
) {
    public LoginCommand {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
    }
}