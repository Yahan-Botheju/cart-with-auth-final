package lk.clean.architecture.cart.api.web.DTOs.product.response;

import lk.clean.architecture.cart.api.web.DTOs.product.response.separation_records.ProductMoneyResponseDTO;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
public class FindProductByIdResponseDTO {
    private UUID productId;
    private String productName;
    private String productDescription;
    private ProductMoneyResponseDTO productPrice;
    private boolean productAvailable;
}
