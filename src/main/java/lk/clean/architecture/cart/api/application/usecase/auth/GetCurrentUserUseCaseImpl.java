package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.models.User;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.application.records.auth.commands.GetCurrentUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.CurrentUserResponse;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
public class GetCurrentUserUseCaseImpl implements GetCurrentUserUseCase {

    private final UserRepository userRepository;

    public GetCurrentUserUseCaseImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public CurrentUserResponse getCurrentUser(GetCurrentUserCommand command) {
        User user = userRepository.findById(command.userId())
                .filter(User::isActive)
                .orElseThrow(() -> new IllegalArgumentException("User not found or inactive"));

        return new CurrentUserResponse(user.getUserId(), user.getEmail());
    }
}