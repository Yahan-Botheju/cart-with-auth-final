package lk.clean.architecture.cart.api.web.DTOs.auth.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RegisterUserResponseDTO {
    private UUID userId;
    private String email;
    private boolean active;
}