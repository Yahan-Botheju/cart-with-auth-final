package lk.clean.architecture.cart.api.application.records.product.results;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

import java.util.UUID;

public record CreateProductResult(
        UUID productId,
        String productName,
        String productDescription,
        MoneyResult productPrice,
        boolean productAvailable
) {
}
