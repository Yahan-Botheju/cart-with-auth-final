package lk.clean.architecture.cart.api.web.DTOs.product.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequestDTO {
    @NotBlank(message = "Product name cannot be empty")
    private String productName;

    @NotBlank(message = "Product description cannot be empty")
    private String productDescription;

    @NotNull(message = "Money cannot be empty")
    private ProductMoneyRequestDTO productPrice;
}
