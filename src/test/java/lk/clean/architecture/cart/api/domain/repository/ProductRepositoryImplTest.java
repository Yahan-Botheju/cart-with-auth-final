package lk.clean.architecture.cart.api.domain.repository;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Optional;

public class ProductRepositoryImplTest {

    //test product save successfully
    @Test
    void shouldSaveProductSuccessfully() {

        ProductRepositoryTest productRepositoryTest = new ProductRepositoryTest();
        Product product = new Product(
                "Test-Product-01",
                "Test-Description-01",
                new Money(new BigDecimal("100"), "LKR"));

        Product savedProduct = productRepositoryTest.save(product);

        assertNotNull(savedProduct, "Product should not be null");
        assertEquals(product.getProductId(), savedProduct.getProductId(), "Product IDs should be same");
    }

    //test product find related to its id
    @Test
    void shouldFindProductByIdSuccessfully() {

        ProductRepositoryTest  cartRepositoryTest = new ProductRepositoryTest();
        Product product = new Product(
                "Test-Product-01",
                "Test-Description-01",
                new Money(new BigDecimal("100"), "LKR"));

        cartRepositoryTest.addProduct(product);

        Optional<Product> findProduct = cartRepositoryTest.findById(product.getProductId());

        assertTrue(findProduct.isPresent(), "Product should exist");
    }

    //test product not exists when find by its id
    @Test
    void shouldReturnEmptyWhenProductNotFound() {

        ProductRepositoryTest cartRepositoryTest = new ProductRepositoryTest();
        Optional<Product> findProduct = cartRepositoryTest.findById(null);

        assertFalse(findProduct.isPresent(), "Product should not exist");
    }
}
