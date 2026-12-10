package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api.application.records.auth.commands.GetCurrentUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.CurrentUserResponse;

public interface GetCurrentUserUseCase {
    CurrentUserResponse getCurrentUser(GetCurrentUserCommand getCurrentUserCommand);
}