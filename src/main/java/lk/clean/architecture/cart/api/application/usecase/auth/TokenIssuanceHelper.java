package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.enums.Role;
import lk.clean.architecture.cart.api._domain.repositories.AccessTokenRepository;
import lk.clean.architecture.cart.api.application.ports.out.RedisRefreshTokenStorePort;
import lk.clean.architecture.cart.api.application.ports.out.TokenHasherPort;

import java.time.Duration;
import java.util.UUID;

record IssuedTokenPair(String accessToken, String rawRefreshUUID, Role role) {}

public class TokenIssuanceHelper {

    private final AccessTokenRepository accessTokenRepository;
    private final TokenHasherPort tokenHasherPort;
    private final RedisRefreshTokenStorePort redisRefreshTokenStorePort;
    private final Duration refreshTokenTtl;

    public TokenIssuanceHelper(
            AccessTokenRepository accessTokenRepository,
            TokenHasherPort tokenHasherPort,
            RedisRefreshTokenStorePort redisRefreshTokenStorePort,
            Duration refreshTokenTtl
    ) {
        this.accessTokenRepository = accessTokenRepository;
        this.tokenHasherPort = tokenHasherPort;
        this.redisRefreshTokenStorePort = redisRefreshTokenStorePort;
        this.refreshTokenTtl = refreshTokenTtl;
    }

    IssuedTokenPair issueTokens(UUID userId, String email, Role role) {
        //generate new access token
        String accessToken = accessTokenRepository.generateAccessToken(userId, email, role);

        /*
         * generate one UUID
         * IN raw format its store in cookie storage
         * then hashed also and store in redis
         */
        String rawRefreshUUID = UUID.randomUUID().toString();
        String hashedRefreshUUID = tokenHasherPort.hash(rawRefreshUUID);

        //save in redis
        redisRefreshTokenStorePort.save(hashedRefreshUUID, userId, refreshTokenTtl);

        return new IssuedTokenPair(accessToken, rawRefreshUUID, role);
    }
}