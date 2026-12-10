package lk.clean.architecture.cart.api.web.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lk.clean.architecture.cart.api.application.records.auth.commands.GetCurrentUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.commands.LoginCommand;
import lk.clean.architecture.cart.api.application.records.auth.commands.RefreshTokenCommand;
import lk.clean.architecture.cart.api.application.records.auth.commands.RegisterUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.AuthTokenResponse;
import lk.clean.architecture.cart.api.application.records.auth.results.CurrentUserResponse;
import lk.clean.architecture.cart.api.application.records.auth.results.LoginResult;
import lk.clean.architecture.cart.api.application.records.auth.results.RefreshTokenResult;
import lk.clean.architecture.cart.api.application.records.auth.results.RegisterUserResult;
import lk.clean.architecture.cart.api.application.usecase.auth.GetCurrentUserUseCase;
import lk.clean.architecture.cart.api.application.usecase.auth.LoginUseCase;
import lk.clean.architecture.cart.api.application.usecase.auth.RefreshTokenUseCase;
import lk.clean.architecture.cart.api.application.usecase.auth.RegisterUserUseCase;
import lk.clean.architecture.cart.api.web.DTOs.auth.request.LoginRequest;
import lk.clean.architecture.cart.api.web.DTOs.auth.request.RegisterUserRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.auth.response.RegisterUserResponseDTO;
import lk.clean.architecture.cart.api.web.cookies.AuthCookieHelper;
import lk.clean.architecture.cart.api.web.webMappers.auth.AuthWebMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUseCase loginUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;
    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final AuthWebMapper authWebMapper;
    private final AuthCookieHelper cookieHelper;
    private final Duration refreshTokenTtl;
    private final boolean cookieSecure;

    public AuthController(
            RegisterUserUseCase registerUserUseCase,
            LoginUseCase loginUseCase,
            RefreshTokenUseCase refreshTokenUseCase,
            GetCurrentUserUseCase getCurrentUserUseCase,
            AuthWebMapper authWebMapper,
            AuthCookieHelper cookieHelper,
            @Value("${app.security.jwt.refresh-token-ttl:7d}") Duration refreshTokenTtl,
            @Value("${app.security.cookie.secure:false}") boolean cookieSecure
    ) {
        this.registerUserUseCase = registerUserUseCase;
        this.loginUseCase = loginUseCase;
        this.refreshTokenUseCase = refreshTokenUseCase;
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.authWebMapper = authWebMapper;
        this.cookieHelper = cookieHelper;
        this.refreshTokenTtl = refreshTokenTtl;
        this.cookieSecure = cookieSecure;
    }

    // register-user
    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponseDTO> register(
            @Valid @RequestBody RegisterUserRequestDTO registerUserRequestDTO
    ) {
        RegisterUserCommand command = authWebMapper.toRegisterUserCommand(registerUserRequestDTO);
        RegisterUserResult result = registerUserUseCase.register(command);
        RegisterUserResponseDTO responseDTO = authWebMapper.toRegisterUserResponseDTO(result);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //login-user
    @PostMapping("/login")
    public ResponseEntity<AuthTokenResponse> login(
            @Valid @RequestBody LoginRequest loginRequest
    ) {
        LoginCommand command = authWebMapper.toLoginCommand(loginRequest);
        LoginResult result = loginUseCase.login(command);

        ResponseCookie refreshCookie = cookieHelper.buildRefreshTokenCookie(
                result.rawRefreshToken(),
                refreshTokenTtl,
                cookieSecure
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(AuthTokenResponse.bearer(result.accessToken()));
    }

    //refresh-token
    @PostMapping("/refresh-token")
    public ResponseEntity<AuthTokenResponse> refresh(HttpServletRequest request) {

        String rawRefreshToken = cookieHelper.extractRefreshToken(request)
                .orElseThrow(() -> new IllegalArgumentException("Refresh token cookie is missing"));

        RefreshTokenCommand command = authWebMapper.toRefreshTokenCommand(rawRefreshToken);
        RefreshTokenResult result = refreshTokenUseCase.refresh(command);

        ResponseCookie rotatedCookie = cookieHelper.buildRefreshTokenCookie(
                result.newRawRefreshToken(),
                refreshTokenTtl,
                cookieSecure
        );

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, rotatedCookie.toString())
                .body(AuthTokenResponse.bearer(result.accessToken()));
    }

    //access-token
    @GetMapping("/access-token")
    public ResponseEntity<CurrentUserResponse> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !(authentication.getPrincipal() instanceof UUID userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        CurrentUserResponse response = getCurrentUserUseCase.getCurrentUser(new GetCurrentUserCommand(userId));

        return ResponseEntity.ok(response);
    }
}