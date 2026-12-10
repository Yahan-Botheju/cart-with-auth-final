package lk.clean.architecture.cart.api.web.DTOs.product.response.product_pagination;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GetAllProductsResponseDTO {
    private List<ProductSummaryDTO> products;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean last;
}
