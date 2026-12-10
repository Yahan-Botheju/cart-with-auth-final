package lk.clean.architecture.cart.api.application.ports.out;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

public interface RedisRefreshTokenStorePort {
    void save(String hashedRefreshToken, UUID userId, Duration ttl);
    Optional<UUID> consume(String hashedRefreshToken);
}