package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api.application.records.product.commands.CreateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.CreateProductResult;
import lk.clean.architecture.cart.api.application.records.separation_commands.MoneyCommand;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.domain.repository.ProductRepositoryTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CreateProductUseCaseImplTest {

    //test create-product
    @Test
    void shouldCreateProductSuccessfully() {
        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject mock dependency to usecase
        CreateProductUseCaseImpl createProductUseCase = new CreateProductUseCaseImpl(productRepositoryTest);

        //create mock inputs and set into command obj
        BigDecimal amount = new BigDecimal("100");
        String currency = "LKR";

        CreateProductCommand createProductCommand = new CreateProductCommand(
                "Test-Product-01",
                "Test-Description-01",
                new MoneyCommand(amount, currency)
        );

        //set to usecase
        CreateProductResult createProductResult = createProductUseCase.createProduct(createProductCommand);

        //find product for test
        Optional<Product> findProduct = productRepositoryTest.findById(createProductResult.productId());

        //expectations
        assertNotNull(createProductResult.productId(), "Created productId should not be null");
        assertEquals("Test-Product-01", createProductResult.productName(), "Product name should be same");
        assertEquals("Test-Description-01", createProductResult.productDescription(), "Product description should be same");
        assertEquals(new MoneyResult(amount, currency), createProductResult.productPrice(), "Product price should be same");
        assertTrue(createProductResult.productAvailable(), "Product should be available");
        assertTrue(findProduct.isPresent(), "Saved product should exist in repository");
        assertEquals(createProductResult.productId(), findProduct.get().getProductId(), "Saved productId should match");
        assertTrue(findProduct.get().isProductAvailable(), "Saved product should be available");

    }
}
