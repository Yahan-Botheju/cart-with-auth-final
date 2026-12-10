package lk.clean.architecture.cart.api._domain.repositories;

import lk.clean.architecture.cart.api._domain.enums.Role;

import java.util.Optional;
import java.util.UUID;

public interface AccessTokenRepository {

    record TokenIdentity(UUID userId, Role role) {}

    String generateAccessToken(UUID userId, String email, Role role);

    Optional<TokenIdentity> extractIdentityIfValid(String token);
}