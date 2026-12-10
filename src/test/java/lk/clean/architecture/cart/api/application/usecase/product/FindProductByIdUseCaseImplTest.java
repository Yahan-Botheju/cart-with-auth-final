package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.domain.repository.ProductRepositoryTest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FindProductByIdUseCaseImplTest {

    //test product is found successfully
    @Test
    void shouldSuccessfullyFindProductById() {

        //mock repo
        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();

        //inject mock repo to usecase
        FindProductByIdUseCaseImpl findProductByIdUseCaseImpl = new FindProductByIdUseCaseImpl(productRepositoryTest);

        //mock product obj
        Product existingProduct = new Product(
                "Wireless-Mouse-01",
                "Ergonomic wireless mouse",
                new Money(new BigDecimal("1500"), "LKR")
        );

        //save product
        Product savedProduct = productRepositoryTest.save(existingProduct);
        //set mock productId to command
        FindProductCommand findProductCommand = new FindProductCommand(savedProduct.getProductId());
        //find product
        FindProductResult findProductResult = findProductByIdUseCaseImpl.findProduct(findProductCommand);

        //expectations
        assertEquals(savedProduct.getProductId(), findProductResult.productId(), "Product ID should be same");
        assertEquals("Wireless-Mouse-01", findProductResult.productName(), "Product name should be same");
        assertEquals("Ergonomic wireless mouse", findProductResult.productDescription(), "Product description should be same");
        assertEquals(new MoneyResult(new BigDecimal("1500"), "LKR"), findProductResult.productPrice(), "Product price should be same");
        assertTrue(findProductResult.productAvailable(), "Product availability should be true");
    }

    //test exception is thrown when product is not available
    @Test
    void shouldThrowProductNotFoundExceptionWhenProductIdDoesNotExist() {

        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();
        FindProductByIdUseCaseImpl findProductByIdUseCaseImpl = new FindProductByIdUseCaseImpl(productRepositoryTest);

        UUID mockProduct = UUID.randomUUID();
        FindProductCommand findProductCommand = new FindProductCommand(mockProduct);

        //expectations
        ProductNotFoundException exception = assertThrows(ProductNotFoundException.class, () -> {
            findProductByIdUseCaseImpl.findProduct(findProductCommand);
        });
        assertEquals("product not found!", exception.getMessage());
    }
}
