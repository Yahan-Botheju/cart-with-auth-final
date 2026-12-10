package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductPageOutput;
import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductResult;

public interface GetAllProductsUseCase {

    GetAllProductPageOutput<GetAllProductResult> execute(int page, int size);

}