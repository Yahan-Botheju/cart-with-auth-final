package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;
import lk.clean.architecture.cart.api.domain.repository.ProductRepositoryTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ChangeProductStatusUseCaseImplTest {

    //should change product status
    @Test
    void shouldSuccessfullyChangeActiveProductIntoDeactivate() {
        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject mock repo to actual dependencies
        ChangeProductStatusUseCaseImpl changeProductStatusUseCaseImpl = new ChangeProductStatusUseCaseImpl(productRepositoryTest);

        //create mock product for save
        Product mockProduct = new Product(
                "test-product-name",
                "test-product-description",
                new Money(new BigDecimal("100"), "LKR")
        );
        //save mock product
        Product savedMockProduct = productRepositoryTest.save(mockProduct);
        //check product is in active state
        assertTrue(savedMockProduct.isProductAvailable(), "Product should be in active state before changing status");
        //input as product to inactive
        ChangeProductStatusCommand changeProductStatusCommand = new ChangeProductStatusCommand(
                savedMockProduct.getProductId(),
                false
        );
        //set to usecase
        ChangeProductStatusResult productStatusResult = changeProductStatusUseCaseImpl.productStatus(changeProductStatusCommand);
        //get saved product
        Optional<Product> optionalMockProduct = productRepositoryTest.findById(savedMockProduct.getProductId());
        //expectations
        assertEquals(savedMockProduct.getProductId(), optionalMockProduct.get().getProductId(), "IDs should be same");
        assertEquals("test-product-name", optionalMockProduct.get().getProductName(), "Product name should be same");
        assertEquals("test-product-description", optionalMockProduct.get().getProductDescription(), "Product description should be same");
        assertEquals(new Money(new BigDecimal("100"), "LKR"), optionalMockProduct.get().getProductPrice(), "Product price should be same");

        assertFalse(optionalMockProduct.get().isProductAvailable(), "Product should be inactive state");
        assertFalse(productStatusResult.productAvailable(), "Result status should be inactive");
    }

    //should change product status
    @Test
    void shouldSuccessfullyChangeInactiveProductIntoActiveStatus() {
        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject mock repo to actual dependencies
        ChangeProductStatusUseCaseImpl changeProductStatusUseCaseImpl = new ChangeProductStatusUseCaseImpl(productRepositoryTest);

        //create mock product for save
        Product mockProduct = new Product(
                "test-product-name",
                "test-product-description",
                new Money(new BigDecimal("100"), "LKR")
        );
        //product inactive
        mockProduct.setProductUnavailable();
        //save mock product
        Product savedMockProduct = productRepositoryTest.save(mockProduct);
        //check product is in active state
        assertFalse(savedMockProduct.isProductAvailable(), "Product should be in inactive state before changing status");
        //input as product to inactive
        ChangeProductStatusCommand changeProductStatusCommand = new ChangeProductStatusCommand(
                savedMockProduct.getProductId(),
                true
        );
        //set to usecase
        ChangeProductStatusResult productStatusResult = changeProductStatusUseCaseImpl.productStatus(changeProductStatusCommand);
        //get saved product
        Optional<Product> optionalMockProduct = productRepositoryTest.findById(savedMockProduct.getProductId());
        //expectations
        assertEquals(savedMockProduct.getProductId(), optionalMockProduct.get().getProductId(), "IDs should be same");
        assertEquals("test-product-name", optionalMockProduct.get().getProductName(), "Product name should be same");
        assertEquals("test-product-description", optionalMockProduct.get().getProductDescription(), "Product description should be same");
        assertEquals(new Money(new BigDecimal("100"), "LKR"), optionalMockProduct.get().getProductPrice(), "Product price should be same");

        assertTrue(optionalMockProduct.get().isProductAvailable(), "Product should be active state");
        assertTrue(productStatusResult.productAvailable(), "Result status should be active");
    }

    //test unavailable product
    @Test
    void shouldThrowProductNotFoundExceptionWhenChangingStatusOfNonExistentProduct() {
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();
        ChangeProductStatusUseCaseImpl changeProductStatusUseCaseImpl = new ChangeProductStatusUseCaseImpl(productRepositoryTest);

        ChangeProductStatusCommand command = new ChangeProductStatusCommand(
                UUID.randomUUID(),
                true
        );

        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class, () -> {
            changeProductStatusUseCaseImpl.productStatus(command);
        });

        assertEquals("Product not found!", exception.getMessage());
    }

    //test active product is gonna active
    @Test
    void shouldThrowIllegalStateExceptionWhenActiveProductGoingToActive(){

        //mock repos
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();
        ChangeProductStatusUseCaseImpl changeProductStatusUseCaseImpl = new ChangeProductStatusUseCaseImpl(productRepositoryTest);

        //create mock product
        Product mockProduct = new Product(
                "test-product-name",
                "test-product-description",
                new Money(new BigDecimal("100"), "LKR")
        );

        //check product is in active state
        assertTrue(mockProduct.isProductAvailable(), "Product in active state");

        //save product
        productRepositoryTest.save(mockProduct);

        //change product state to active
        ChangeProductStatusCommand changeProductStatusCommand = new ChangeProductStatusCommand(
                mockProduct.getProductId(),
                true
        );

        //get saved product
        Optional<Product> optionalMockProduct = productRepositoryTest.findById(mockProduct.getProductId());

        //expectations
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            changeProductStatusUseCaseImpl.productStatus(changeProductStatusCommand);
        });

        assertEquals(mockProduct.getProductId(), optionalMockProduct.get().getProductId(), "IDs should be same");
        assertEquals(mockProduct.getProductName(), optionalMockProduct.get().getProductName(), "Product name should be same");
        assertEquals("Product is already in active state!", exception.getMessage());
    }

    //test inactive product is gonna inactive
    @Test
    void shouldThrowIllegalStateExceptionWhenDeactivateProductGoingToDeactivate(){

        //mock repos
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();
        ChangeProductStatusUseCaseImpl changeProductStatusUseCaseImpl = new ChangeProductStatusUseCaseImpl(productRepositoryTest);

        //create mock product
        Product mockProduct = new Product(
                "test-product-name",
                "test-product-description",
                new Money(new BigDecimal("100"), "LKR")
        );

        //make product deactivate
        mockProduct.setProductUnavailable();

        //check product is in deactivate state
        assertFalse(mockProduct.isProductAvailable(), "Product in deactivate state");

        //save product
        productRepositoryTest.save(mockProduct);

        //change product state to deactivate
        ChangeProductStatusCommand changeProductStatusCommand = new ChangeProductStatusCommand(
                mockProduct.getProductId(),
                false
        );

        //get saved product
        Optional<Product> optionalMockProduct = productRepositoryTest.findById(mockProduct.getProductId());

        //expectations
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            changeProductStatusUseCaseImpl.productStatus(changeProductStatusCommand);
        });

        assertEquals(mockProduct.getProductId(), optionalMockProduct.get().getProductId(), "IDs should be same");
        assertEquals(mockProduct.getProductName(), optionalMockProduct.get().getProductName(), "Product name should be same");
        assertEquals("Product is already in inactive state!", exception.getMessage());
    }

}
