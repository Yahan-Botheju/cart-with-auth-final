package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.models.User;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api._domain.repositories.AccessTokenRepository;
import lk.clean.architecture.cart.api.application.ports.out.RedisRefreshTokenStorePort;
import lk.clean.architecture.cart.api.application.ports.out.TokenHasherPort;
import lk.clean.architecture.cart.api.application.records.auth.commands.RefreshTokenCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.RefreshTokenResult;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.UUID;

@Transactional(readOnly = true)
public class RefreshTokenUseCaseImpl implements RefreshTokenUseCase {

    private final UserRepository userRepository;
    private final TokenHasherPort tokenHasherPort;
    private final RedisRefreshTokenStorePort refreshTokenStorePort;
    private final TokenIssuanceHelper tokenIssuanceHelper;

    public RefreshTokenUseCaseImpl(
            UserRepository userRepository,
            TokenHasherPort tokenHasherPort,
            RedisRefreshTokenStorePort refreshTokenStorePort,
            TokenIssuanceHelper tokenIssuanceHelper
    ) {
        this.userRepository = userRepository;
        this.tokenHasherPort = tokenHasherPort;
        this.refreshTokenStorePort = refreshTokenStorePort;
        this.tokenIssuanceHelper = tokenIssuanceHelper;
    }

    //generate new refresh token
    @Override
    public RefreshTokenResult refresh(RefreshTokenCommand refreshTokenCommand) {
        //make client raw UUID into HASHED
        String clientUUIDHashed = tokenHasherPort.hash(refreshTokenCommand.rawRefreshToken());

        //match redis HASHED UUID and client HASHED UUID
        UUID userId = refreshTokenStorePort.consume(clientUUIDHashed)
                .orElseThrow(() -> new IllegalStateException("Invalid or expired refresh token"));

        User user = userRepository.findById(userId)
                .filter(User::isActive)
                .orElseThrow(() -> new IllegalStateException("User account is inactive or not found"));

        //get new tokens
        IssuedTokenPair tokens = tokenIssuanceHelper.issueTokens(user.getUserId(), user.getEmail(), user.getRole());

        return new RefreshTokenResult(
                tokens.accessToken(),
                tokens.rawRefreshUUID()
        );
    }
}