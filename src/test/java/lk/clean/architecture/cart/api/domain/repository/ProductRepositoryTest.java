package lk.clean.architecture.cart.api.domain.repository;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;

import java.util.*;

public class ProductRepositoryTest implements ProductRepository {

    Map<UUID, Product> products = new HashMap<>();

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public List<Product> getAllProducts(int page, int size) {
        return List.of();
    }

    @Override
    public long countProducts() {
        return 0;
    }

    @Override
    public Optional<Product> findById(UUID productId) {
        return Optional.ofNullable(products.get(productId));
    }

    @Override
    public Product save(Product product) {
        products.put(product.getProductId(), product);
        return product;
    }

    //initiate method for add values into map
    public Product addProduct(Product product) {
        products.put(product.getProductId(), product);
        return product;
    }
}
