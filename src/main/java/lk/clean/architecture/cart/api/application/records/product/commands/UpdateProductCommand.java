package lk.clean.architecture.cart.api.application.records.product.commands;

import lk.clean.architecture.cart.api.application.records.separation_commands.MoneyCommand;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateProductCommand(
        UUID productId,
        String productName,
        String productDescription,
        MoneyCommand productPrice
) {
    public UpdateProductCommand {

        if (productId == null) {
            throw new IllegalArgumentException("productId cannot be null");
        }
        if (productName == null || productName.trim().isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty!");
        }
        if (productDescription == null || productDescription.trim().isBlank()) {
            throw new IllegalArgumentException("Product description cannot be empty!");
        }
        if (productPrice == null || productPrice.amount() == null || productPrice.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero!");
        }
    }
}
