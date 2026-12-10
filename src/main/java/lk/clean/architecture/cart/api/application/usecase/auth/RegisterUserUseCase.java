package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api.application.records.auth.commands.RegisterUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.RegisterUserResult;

public interface RegisterUserUseCase {
    RegisterUserResult register(RegisterUserCommand registerUserCommand);
}
