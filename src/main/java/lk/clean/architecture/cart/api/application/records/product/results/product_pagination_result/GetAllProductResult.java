package lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

import java.util.UUID;

public record GetAllProductResult(
        UUID productId,
        String productName,
        String productDescription,
        MoneyResult productPrice,
        boolean productAvailable
) {
    public GetAllProductResult {
        if (productId == null) {
            throw new IllegalArgumentException("productId cannot be empty");
        }
        if (productName == null || productName.trim().isBlank()) {
            throw new IllegalArgumentException("productName cannot be empty");
        }
        if (productDescription == null || productDescription.trim().isBlank()) {
            throw new IllegalArgumentException("productDescription cannot be empty");
        }
        if (productPrice == null) {
            throw new IllegalArgumentException("productPrice cannot be empty");
        }
    }
}
