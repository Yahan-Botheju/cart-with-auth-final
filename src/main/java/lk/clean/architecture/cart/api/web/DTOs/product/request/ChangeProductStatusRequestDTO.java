package lk.clean.architecture.cart.api.web.DTOs.product.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ChangeProductStatusRequestDTO {
    @NotNull(message = "Product state cannot be empty")
    private Boolean productStatus;
}
