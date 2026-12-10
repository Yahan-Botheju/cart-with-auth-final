package lk.clean.architecture.cart.api.application.ports.out;

public interface PasswordVerifierPort {
    boolean matches(String rawPassword, String passwordHash);
}