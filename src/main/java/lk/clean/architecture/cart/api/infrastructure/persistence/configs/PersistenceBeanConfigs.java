package lk.clean.architecture.cart.api.infrastructure.persistence.configs;

import lk.clean.architecture.cart.api._domain.repositories.CartRepository;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.CartRepositoryImpl;
import lk.clean.architecture.cart.api.infrastructure.persistence.ProductRepositoryImpl;
import lk.clean.architecture.cart.api.infrastructure.persistence.UserRepositoryImpl;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.CartJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.ProductJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.jpa.UserJpaRepository;
import lk.clean.architecture.cart.api.infrastructure.persistence.persistenceMappers.PersistenceMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PersistenceBeanConfigs {

    // cart repository
    @Bean
    public CartRepository cartRepository(
            CartJpaRepository cartJpaRepository,
            PersistenceMapper persistenceMapper,
            ProductRepository productRepository
    ) {
        return new CartRepositoryImpl(cartJpaRepository, persistenceMapper, productRepository);
    }

    //product repository
    @Bean
    public ProductRepository productRepository(
            ProductJpaRepository productJpaRepository,
            PersistenceMapper persistenceMapper
    ){
        return new ProductRepositoryImpl(productJpaRepository, persistenceMapper);
    }


    //user repository
    @Bean
    public UserRepository userRepository(
            UserJpaRepository userJpaRepository,
            PersistenceMapper persistenceMapper
    ) {
        return new UserRepositoryImpl(userJpaRepository, persistenceMapper);
    }
}
