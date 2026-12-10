package lk.clean.architecture.cart.api._domain.repositories;

import lk.clean.architecture.cart.api._domain.models.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {

     //get all products (paginated)
    List<Product> getAllProducts(int page, int size);

    //total product count for pagination metadata
    long countProducts();

    //get product by id
    Optional<Product> findById(UUID productId);

    //save product
    Product save(Product product);
}