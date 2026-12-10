package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;

public interface FindProductByIdUseCase {

    //get single product related to its id
    FindProductResult findProduct(FindProductCommand findProductCommand);
}
