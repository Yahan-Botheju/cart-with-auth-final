package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;

public interface ChangeProductStatusUseCase {
    //change product status
    ChangeProductStatusResult productStatus(ChangeProductStatusCommand changeProductStatusCommand);
}
