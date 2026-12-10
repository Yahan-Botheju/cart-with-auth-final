package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.UpdateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.UpdateProductResult;
import lk.clean.architecture.cart.api.application.records.separation_commands.MoneyCommand;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.domain.repository.ProductRepositoryTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateProductUseCaseImplTest {

    //test update-product
    @Test
    void shouldSuccessfullyUpdateProduct() {
        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject mock repo to dependency
        UpdateProductUseCaseImpl updateProductUseCaseImpl = new UpdateProductUseCaseImpl(productRepositoryTest);

        //create available mock product
        Product existingProduct = new Product(
                "Old-Product-01",
                "Old-Description-01",
                new Money(new BigDecimal("100"), "LKR")
        );
        //save available mock product
        Product savedProduct = productRepositoryTest.save(existingProduct);

        //create new mock product for update
        BigDecimal newAmount = new BigDecimal("250");
        String newCurrency = "LKR";

        //new mock product initiate as command obj
        UpdateProductCommand updateProductCommand = new UpdateProductCommand(
                savedProduct.getProductId(),
                "Updated-Product-01",
                "Updated-Description-01",
                new MoneyCommand(newAmount, newCurrency)
        );
        //set to update
        UpdateProductResult updateProductResult = updateProductUseCaseImpl.updateProduct(updateProductCommand);

        //get updated product
        Optional<Product> findProduct = productRepositoryTest.findById(savedProduct.getProductId());

        //expectations
        assertEquals(savedProduct.getProductId(), updateProductResult.productId(), "Product ID should be same");
        assertEquals("Updated-Product-01", updateProductResult.productName(), "Updated product name should be same");
        assertEquals("Updated-Description-01", updateProductResult.productDescription(), "Updated product description should be same");
        assertEquals(new MoneyResult(newAmount, newCurrency), updateProductResult.productPrice(), "Updated product price should be same");
        assertTrue(findProduct.isPresent(), "Updated product should exist in repository");
        assertEquals("Updated-Product-01", findProduct.get().getProductName(), "Repository product name should be updated");
        assertEquals(new BigDecimal("250"), findProduct.get().getProductPrice().amount(), "Repository product price should be updated");
    }

    //test exceptions is thrown when unavailable product is found
    @Test
    void shouldThrowProductNotFoundExceptionWhenUpdatingNonExistentProduct() {

        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject dependencies
        UpdateProductUseCaseImpl updateProductUseCaseImpl = new UpdateProductUseCaseImpl(productRepositoryTest);

        //non existence product
        UUID fakeProductId = UUID.randomUUID();

        UpdateProductCommand updateProductCommand = new UpdateProductCommand(
                fakeProductId,
                "Updated-Product-01",
                "Updated-Description-01",
                new MoneyCommand(new BigDecimal("250"), "LKR")
        );

        //expectations
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class, () -> {
            updateProductUseCaseImpl.updateProduct(updateProductCommand);
        });
        assertEquals("Product is not found!", exception.getMessage());
    }
}
