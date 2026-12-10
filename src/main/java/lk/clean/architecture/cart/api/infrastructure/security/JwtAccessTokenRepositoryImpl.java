package lk.clean.architecture.cart.api.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lk.clean.architecture.cart.api._domain.enums.Role;
import lk.clean.architecture.cart.api._domain.repositories.AccessTokenRepository;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

public class JwtAccessTokenRepositoryImpl implements AccessTokenRepository {

    private final SecretKey signingKey;
    private final Duration accessTokenTtl;

    public JwtAccessTokenRepositoryImpl(String secret, Duration accessTokenTtl) {
        if (secret == null || secret.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalArgumentException("JWT secret must be at least 32 bytes (256 bits) long");
        }
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenTtl = accessTokenTtl;
    }

    //sign access token
    @Override
    public String generateAccessToken(UUID userId, String email, Role role) {
        Instant now = Instant.now();
        Instant expiry = now.plus(accessTokenTtl);

        return Jwts.builder()
                .subject(userId.toString())
                .claim("email", email)
                .claim("role", role.name())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(signingKey)
                .compact();
    }

    //validate userId and role
    @Override
    public Optional<TokenIdentity> extractIdentityIfValid(String token) {
        return parseClaims(token).flatMap(claims -> {

            String subject = claims.getSubject();
            String roleClaim = claims.get("role", String.class);

            if (subject == null || subject.isBlank() || roleClaim == null || roleClaim.isBlank()) {
                return Optional.empty();
            }
            try {
                return Optional.of(new TokenIdentity(
                        UUID.fromString(subject.trim()),
                        Role.valueOf(roleClaim.trim().toUpperCase(Locale.ROOT))
                ));
            } catch (IllegalArgumentException ex) {
                return Optional.empty();
            }
        });
    }

    private Optional<Claims> parseClaims(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(signingKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return Optional.ofNullable(claims);
        } catch (JwtException | IllegalArgumentException ex) {
            return Optional.empty();
        }
    }
}