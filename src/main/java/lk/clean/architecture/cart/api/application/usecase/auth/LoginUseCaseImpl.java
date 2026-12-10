package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.models.User;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.application.ports.out.PasswordVerifierPort;
import lk.clean.architecture.cart.api.application.records.auth.commands.LoginCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.LoginResult;
import org.springframework.transaction.annotation.Transactional;


import java.util.Locale;

@Transactional(readOnly = true)
public class LoginUseCaseImpl implements LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordVerifierPort passwordVerifierPort;
    private final TokenIssuanceHelper tokenIssuanceHelper;

    public LoginUseCaseImpl(
            UserRepository userRepository,
            PasswordVerifierPort passwordVerifierPort,
            TokenIssuanceHelper tokenIssuanceHelper
    ) {
        this.userRepository = userRepository;
        this.passwordVerifierPort = passwordVerifierPort;
        this.tokenIssuanceHelper = tokenIssuanceHelper;
    }

    //login user
    @Override
    public LoginResult login(LoginCommand loginCommand) {

        String normalizedEmail = loginCommand.email().trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        if (!user.isActive() || !passwordVerifierPort.matches(loginCommand.rawPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        //get tokens
        IssuedTokenPair tokens = tokenIssuanceHelper.issueTokens(user.getUserId(), user.getEmail(), user.getRole());

        return new LoginResult(
                user.getUserId(),
                user.getEmail(),
                tokens.accessToken(),
                tokens.rawRefreshUUID()
        );
    }
}