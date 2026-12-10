package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api.application.records.auth.commands.RefreshTokenCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.RefreshTokenResult;

public interface RefreshTokenUseCase {
    RefreshTokenResult refresh(RefreshTokenCommand command);
}