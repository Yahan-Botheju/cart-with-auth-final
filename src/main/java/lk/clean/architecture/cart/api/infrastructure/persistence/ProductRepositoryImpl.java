package lk.clean.architecture.cart.api.infrastructure.persistence;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.ProductEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.ProductJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.persistenceMappers.PersistenceMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository productJpaRepository;
    private final PersistenceMapper persistenceMapper;

    public ProductRepositoryImpl(ProductJpaRepository productJpaRepository, PersistenceMapper persistenceMapper) {
        this.productJpaRepository = productJpaRepository;
        this.persistenceMapper = persistenceMapper;
    }

    //get all products
    @Override
    public List<Product> getAllProducts(int page, int size) {
        Page<ProductEntity> entityPage = productJpaRepository.findAll(PageRequest.of(page, size));

        return entityPage.stream()
                .map(persistenceMapper::toProductDomainModel)
                .toList();
    }

    //get product count
    @Override
    public long countProducts() {
        return productJpaRepository.count();
    }

    //find product by id
    @Override
    public Optional<Product> findById(UUID productId) {
        return productJpaRepository.findById(productId)
                .map(persistenceMapper::toProductDomainModel);
    }

    //save product
    @Override
    public Product save(Product product) {
        ProductEntity productEntity = persistenceMapper.toProductEntity(product);
        ProductEntity savedProductEntity = productJpaRepository.save(productEntity);
        return persistenceMapper.toProductDomainModel(savedProductEntity);
    }
}