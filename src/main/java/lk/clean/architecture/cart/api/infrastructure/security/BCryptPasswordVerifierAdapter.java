package lk.clean.architecture.cart.api.infrastructure.security;

import lk.clean.architecture.cart.api.application.ports.out.PasswordVerifierPort;
import org.springframework.security.crypto.password.PasswordEncoder;

public class BCryptPasswordVerifierAdapter implements PasswordVerifierPort {

    private final PasswordEncoder passwordEncoder;

    public BCryptPasswordVerifierAdapter(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean matches(String rawPassword, String passwordHash) {
        if (rawPassword == null || passwordHash == null) {
            return false;
        }
        return passwordEncoder.matches(rawPassword, passwordHash);
    }
}