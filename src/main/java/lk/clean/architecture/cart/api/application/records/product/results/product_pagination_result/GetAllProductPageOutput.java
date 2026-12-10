package lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result;

import java.util.List;

public record GetAllProductPageOutput<T>(
        List<T> content,
        //meta data
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {
}
