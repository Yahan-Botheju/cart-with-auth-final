package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.UpdateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.UpdateProductResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

public class UpdateProductUseCaseImpl implements UpdateProductUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public UpdateProductUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public UpdateProductResult updateProduct(UpdateProductCommand updateProductCommand) {

        Product product = productRepository.findById(updateProductCommand.productId())
                .orElseThrow(() -> new ProductNotFoundException("Product is not found!"));

        //update product through domain
        product.updateProduct(
                updateProductCommand.productName(),
                updateProductCommand.productDescription(),
                new Money(updateProductCommand.productPrice().amount(), updateProductCommand.productPrice().currency())
        );
        //save updated product
        Product updatedProduct = productRepository.save(product);

        return new  UpdateProductResult(
                updatedProduct.getProductId(),
                updatedProduct.getProductName(),
                updatedProduct.getProductDescription(),
                new MoneyResult(updatedProduct.getProductPrice().amount(), updatedProduct.getProductPrice().currency()),
                updatedProduct.isProductAvailable()
        );
    }
}
