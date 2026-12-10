package lk.clean.architecture.cart.api.infrastructure.persistence;

import lk.clean.architecture.cart.api.application.ports.out.RedisRefreshTokenStorePort;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Duration;
import java.util.Optional;
import java.util.UUID;

public class RedisRefreshTokenStoreAdapter implements RedisRefreshTokenStorePort {


    private final StringRedisTemplate redisTemplate;
    private final String KEY_PREFIX;

    public RedisRefreshTokenStoreAdapter(
            StringRedisTemplate redisTemplate,
            String KEY_PREFIX
    ) {
        this.redisTemplate = redisTemplate;
        this.KEY_PREFIX = KEY_PREFIX;
    }

    @Override
    public Optional<UUID> consume(String hashedRefreshToken) {

        String key = KEY_PREFIX + hashedRefreshToken;
        //atomic process, GET and DELETE token as one operation
        String value = redisTemplate.opsForValue().getAndDelete(key);

        if (value == null || value.isBlank()) {
            return Optional.empty();
        }
        return Optional.of(UUID.fromString(value));
    }

    @Override
    public void save(String hashedRefreshToken, UUID userId, Duration ttl) {
        String key = KEY_PREFIX + hashedRefreshToken;
        redisTemplate.opsForValue().set(key, userId.toString(), ttl);
    }

}