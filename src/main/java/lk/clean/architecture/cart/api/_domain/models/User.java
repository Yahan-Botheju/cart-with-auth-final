package lk.clean.architecture.cart.api._domain.models;

import lk.clean.architecture.cart.api._domain.enums.Role;

import java.util.Locale;
import java.util.UUID;

public class User {

    private final UUID userId;
    private String email;
    private String passwordHash;
    private Role role;
    private boolean active;

    /* __CONSTRUCTOR__ */

    public User(String email, String passwordHash) {
        this.userId = UUID.randomUUID();
        this.email = validateAndNormalizeEmail(email);
        this.passwordHash = validatePasswordHash(passwordHash);
        this.role = role != null ? role : Role.USER;
        this.active = true;
    }

    /* __PRIVATE_CONSTRUCTOR__ */

    private User(UUID userId, String email, String passwordHash, Role role, boolean active) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        this.userId = userId;
        this.email = validateAndNormalizeEmail(email);
        this.passwordHash = validatePasswordHash(passwordHash);
        this.role = role != null ? role : Role.USER;
        this.active = active;
    }

    /* __FACTORY_METHOD__ */

    public static User reconstruct(UUID userId, String email, String passwordHash,Role role, boolean active) {
        return new User(userId, email, passwordHash, role, active);
    }

    /* __GETTERS__ */

    public UUID getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public boolean isActive() {
        return active;
    }

    public Role getRole() {
        return role;
    }

    /* __HELPER_VALIDATIONS__ */

    private String validateAndNormalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        String normalized = email.trim().toLowerCase(Locale.ROOT);
        if (!normalized.contains("@") || normalized.startsWith("@") || normalized.endsWith("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return normalized;
    }

    private String validatePasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash cannot be empty");
        }
        return passwordHash;
    }
}