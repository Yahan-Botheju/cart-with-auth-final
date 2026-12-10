package lk.clean.architecture.cart.api.application.records.auth.results;

public record AuthTokenResponse(
        String accessToken,
        String tokenType
) {
    public static AuthTokenResponse bearer(String accessToken) {
        return new AuthTokenResponse(accessToken, "Bearer-token");
    }
}