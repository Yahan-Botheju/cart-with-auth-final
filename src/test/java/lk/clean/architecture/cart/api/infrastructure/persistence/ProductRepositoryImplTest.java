package lk.clean.architecture.cart.api.infrastructure.persistence;

import lk.clean.architecture.cart.api._domain.models.Money;
import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.ProductEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.ProductJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.persistenceMappers.PersistenceMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductRepositoryImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductJpaRepository productJpaRepository;

    @Mock
    private PersistenceMapper persistenceMapper;

    @InjectMocks
    private ProductRepositoryImpl productRepositoryImpl;

    //test product-find-by-id successfully
    @Test
    void shouldFindProductByIdSuccessfully() {
        //create mock inputs
        UUID productId = UUID.randomUUID();
        ProductEntity productEntity = new ProductEntity();
        Product expectedProduct = new Product(
                productId,
                "Test-Product-01",
                "Test-Description-01",
                new Money(new BigDecimal("100.00"), "LKR"),
                true
        );
        //mock methods
        when(productJpaRepository.findById(productId)).thenReturn(Optional.of(productEntity));
        when(persistenceMapper.toProductDomainModel(productEntity)).thenReturn(expectedProduct);


        Optional<Product> result = productRepositoryImpl.findById(productId);

        //expectations
        assertTrue(result.isPresent(), "Product should be present");
        assertEquals(productId, result.get().getProductId());
        assertEquals("Test-Product-01", result.get().getProductName());
        assertEquals("Test-Description-01", result.get().getProductDescription());
        assertEquals(new BigDecimal("100.00"), result.get().getProductPrice().amount());
        assertEquals("LKR", result.get().getProductPrice().currency());
        //verify
        verify(productJpaRepository).findById(productId);
        verify(persistenceMapper).toProductDomainModel(productEntity);
    }

    //test product save successfully
    @Test
    void shouldSaveProductSuccessfully() {
        //mock inputs
        UUID productId = UUID.randomUUID();
        Product inputProduct = new Product(
                productId,
                "Test-Product-01",
                "Test-Description-01",
                new Money(new BigDecimal("150.00"), "LKR"),
                true
        );

        ProductEntity productEntity = new ProductEntity();
        ProductEntity savedProductEntity = new ProductEntity();

        when(persistenceMapper.toProductEntity(inputProduct)).thenReturn(productEntity);
        when(productJpaRepository.save(productEntity)).thenReturn(savedProductEntity);
        when(persistenceMapper.toProductDomainModel(savedProductEntity)).thenReturn(inputProduct);

        Product savedProduct = productRepositoryImpl.save(inputProduct);

        //expectations
        assertNotNull(savedProduct, "Saved product should not be null");
        assertEquals(productId, savedProduct.getProductId());
        assertEquals("Test-Product-01", savedProduct.getProductName());
        assertEquals(new BigDecimal("150.00"), savedProduct.getProductPrice().amount());

        verify(persistenceMapper).toProductEntity(inputProduct);
        verify(productJpaRepository).save(productEntity);
        verify(persistenceMapper).toProductDomainModel(savedProductEntity);
    }
}
