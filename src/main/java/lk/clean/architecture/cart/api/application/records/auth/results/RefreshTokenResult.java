package lk.clean.architecture.cart.api.application.records.auth.results;

public record RefreshTokenResult(
        String accessToken,
        String newRawRefreshToken
) {}