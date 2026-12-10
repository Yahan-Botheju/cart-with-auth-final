package lk.clean.architecture.cart.api.application.records.product.commands;

import java.util.UUID;

public record ChangeProductStatusCommand(
        UUID productId,
        Boolean productStatus
) {
    public ChangeProductStatusCommand {
        if(productId == null){
            throw new IllegalArgumentException("productId cannot be null");
        }
        if (productStatus == null) {
            throw new IllegalArgumentException("productStatus cannot be empty");
        }
    }
}
