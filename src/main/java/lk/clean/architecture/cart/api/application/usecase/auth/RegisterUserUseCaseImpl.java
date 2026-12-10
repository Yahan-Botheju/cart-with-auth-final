package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.models.User;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.application.ports.out.PasswordEncoderPort;
import lk.clean.architecture.cart.api.application.records.auth.commands.RegisterUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.RegisterUserResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Transactional
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoderPort passwordEncoderPort;

    public RegisterUserUseCaseImpl(
            UserRepository userRepository,
            PasswordEncoderPort passwordEncoderPort
    ) {
        this.userRepository = userRepository;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    @Override
    public RegisterUserResult register(RegisterUserCommand command) {
        String normalizedEmail = command.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException("Email is already registered!");
        }

        String hashedPassword = passwordEncoderPort.encode(command.rawPassword());
        User newUser = new User(normalizedEmail, hashedPassword);
        User savedUser = userRepository.save(newUser);

        return new RegisterUserResult(
                savedUser.getUserId(),
                savedUser.getEmail(),
                savedUser.isActive()
        );
    }
}