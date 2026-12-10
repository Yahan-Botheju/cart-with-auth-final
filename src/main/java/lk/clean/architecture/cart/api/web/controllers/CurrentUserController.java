package lk.clean.architecture.cart.api.web.controllers;

import lk.clean.architecture.cart.api.application.records.auth.commands.GetCurrentUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.CurrentUserResponse;
import lk.clean.architecture.cart.api.application.usecase.auth.GetCurrentUserUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
public class CurrentUserController {

    //inject required dependencies
    private final GetCurrentUserUseCase getCurrentUserUseCase;

    public CurrentUserController(GetCurrentUserUseCase getCurrentUserUseCase) {
        this.getCurrentUserUseCase = getCurrentUserUseCase;
    }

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