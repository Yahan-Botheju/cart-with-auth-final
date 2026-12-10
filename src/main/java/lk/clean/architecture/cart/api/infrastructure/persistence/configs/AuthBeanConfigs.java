package lk.clean.architecture.cart.api.infrastructure.persistence.configs;

import lk.clean.architecture.cart.api._domain.repositories.AccessTokenRepository;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.application.ports.out.*;
import lk.clean.architecture.cart.api.application.usecase.auth.*;
import lk.clean.architecture.cart.api.infrastructure.persistence.RedisRefreshTokenStoreAdapter;
import lk.clean.architecture.cart.api.infrastructure.security.BCryptPasswordEncoderAdapter;
import lk.clean.architecture.cart.api.infrastructure.security.BCryptPasswordVerifierAdapter;
import lk.clean.architecture.cart.api.infrastructure.security.JwtAccessTokenRepositoryImpl;
import lk.clean.architecture.cart.api.infrastructure.security.Sha256TokenHasherAdapter;
import lk.clean.architecture.cart.api.infrastructure.security.filter.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Duration;

@Configuration
public class AuthBeanConfigs {

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(AccessTokenRepository accessTokenPort) {
        return new JwtAuthenticationFilter(accessTokenPort);
    }

    // Config එකේ එක bean එකක්
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public BCryptPasswordEncoderAdapter bCryptPasswordEncoderAdapter(PasswordEncoder passwordEncoder) {
        return new BCryptPasswordEncoderAdapter(passwordEncoder);
    }

    @Bean
    public BCryptPasswordVerifierAdapter bCryptPasswordVerifierAdapter(PasswordEncoder passwordEncoder) {
        return new BCryptPasswordVerifierAdapter(passwordEncoder);
    }

    @Bean
    public TokenHasherPort tokenHasherPort() {
        return new Sha256TokenHasherAdapter();
    }

    @Bean
    public RedisRefreshTokenStorePort refreshTokenStorePort(
            StringRedisTemplate redisTemplate,
            @Value("${app.security.redis.refresh-token-prefix}") String KEY_PREFIX
    ) {
        return new RedisRefreshTokenStoreAdapter(redisTemplate, KEY_PREFIX);
    }

    @Bean
    public AccessTokenRepository accessTokenPort(
            @Value("${app.security.jwt.secret}") String secret,
            @Value("${app.security.jwt.access-token-ttl}") Duration accessTokenTtl
    ) {
        return new JwtAccessTokenRepositoryImpl(secret, accessTokenTtl);
    }

    @Bean
    public LoginUseCase loginUseCase(
            UserRepository userRepository,
            PasswordVerifierPort passwordVerifierPort,
            TokenIssuanceHelper tokenIssuanceHelper
    ) {
        return new LoginUseCaseImpl(
                userRepository,
                passwordVerifierPort,
                tokenIssuanceHelper
        );
    }

    @Bean
    public RefreshTokenUseCase refreshTokenUseCase(
            UserRepository userRepository,
            TokenHasherPort tokenHasherPort,
            RedisRefreshTokenStorePort refreshTokenStorePort,
            TokenIssuanceHelper tokenIssuanceHelper
    ) {
        return new RefreshTokenUseCaseImpl(
                userRepository,
                tokenHasherPort,
                refreshTokenStorePort,
                tokenIssuanceHelper
        );
    }

    @Bean
    public TokenIssuanceHelper tokenIssuanceHelper(
            AccessTokenRepository accessTokenRepository,
            TokenHasherPort tokenHasherPort,
            RedisRefreshTokenStorePort redisRefreshTokenStorePort,
            @Value("${app.security.jwt.refresh-token-ttl}") Duration refreshTokenTtl) {
        return new TokenIssuanceHelper(
                accessTokenRepository,
                tokenHasherPort,
                redisRefreshTokenStorePort,
                refreshTokenTtl
        );
    }

}