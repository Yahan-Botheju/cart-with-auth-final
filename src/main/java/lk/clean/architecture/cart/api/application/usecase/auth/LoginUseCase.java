package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api.application.records.auth.commands.LoginCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.LoginResult;

public interface LoginUseCase {
    LoginResult login(LoginCommand command);
}