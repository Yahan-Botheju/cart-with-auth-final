package lk.clean.architecture.cart.api.application.records.product.results;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

import java.util.UUID;

public record ChangeProductStatusResult(
        UUID productId,
        String productName,
        String productDescription,
        MoneyResult productPrice,
        boolean productAvailable
) {
    public ChangeProductStatusResult {
        if (productId == null) {
            throw new IllegalArgumentException("product ID cannot be empty!");
        }
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("product name cannot be empty!");
        }
        if (productPrice == null) {
            throw new IllegalArgumentException("product price cannot be empty!");
        }
    }
}
