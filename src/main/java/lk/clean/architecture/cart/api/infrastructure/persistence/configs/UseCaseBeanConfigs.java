package lk.clean.architecture.cart.api.infrastructure.persistence.configs;

import lk.clean.architecture.cart.api._domain.repositories.CartRepository;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api._domain.repositories.UserRepository;
import lk.clean.architecture.cart.api.application.ports.out.PasswordEncoderPort;
import lk.clean.architecture.cart.api.application.usecase.auth.GetCurrentUserUseCase;
import lk.clean.architecture.cart.api.application.usecase.auth.GetCurrentUserUseCaseImpl;
import lk.clean.architecture.cart.api.application.usecase.auth.RegisterUserUseCase;
import lk.clean.architecture.cart.api.application.usecase.auth.RegisterUserUseCaseImpl;
import lk.clean.architecture.cart.api.application.usecase.cart.*;
import lk.clean.architecture.cart.api.application.usecase.product.*;
import lk.clean.architecture.cart.api.infrastructure.security.BCryptPasswordEncoderAdapter;
 import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseBeanConfigs {

    /* __CART__ */

    //add to cart usecase
    @Bean
    public AddItemToCartUseCase addItemToCartUseCase(
            CartRepository cartRepository,
            ProductRepository productRepository
    ) {
        return new AddItemToCartUseCaseImpl(cartRepository, productRepository);
    }

    //create cart
    @Bean
    public CreateCartUseCase createCartUseCase(CartRepository cartRepository) {
        return new CreateCartUseCaseImpl(cartRepository);
    }

    //update cart
    @Bean
    public UpdateCartItemQuantityUseCase updateCartItemQuantityUseCase(CartRepository  cartRepository) {
        return new UpdateCartItemQuantityUseCaseImpl(cartRepository);
    }

    //remove cart
    @Bean
    public RemoveItemFromCartUseCase removeItemFromCartUseCase(CartRepository cartRepository) {
        return new RemoveItemFromCartUseCaseImpl(cartRepository);
    }

    //clear cart
    @Bean
    public ClearCartUseCase clearCartUseCase(CartRepository cartRepository) {
        return new ClearCartUseCaseImpl(cartRepository);
    }

    //get cart
    @Bean
    public GetCartUseCase getCartUseCase(CartRepository cartRepository) {
        return new GetCartUseCaseImpl(cartRepository);
    }

    /* __PRODUCTS__ */

    //create-product
    @Bean
    public CreateProductUseCase  createProductUseCase(ProductRepository productRepository) {
        return new CreateProductUseCaseImpl(productRepository);
    }

    //update-product
    @Bean
    public UpdateProductUseCase updateProductUseCase(ProductRepository productRepository) {
        return new UpdateProductUseCaseImpl(productRepository);
    }

    //find-product-by-id
    @Bean
    public FindProductByIdUseCase findProductByIdUseCase(ProductRepository productRepository) {
        return new FindProductByIdUseCaseImpl(productRepository);
    }

    //change product-status
    @Bean
    public ChangeProductStatusUseCase changeProductStatusUseCase(ProductRepository productRepository) {
        return new ChangeProductStatusUseCaseImpl(productRepository);
    }

    //get-all-products
    @Bean
    public GetAllProductsUseCase getAllProductsUseCase(ProductRepository productRepository) {
        return new GetAllProductUseCaseImpl(productRepository);
    }


    @Bean
    public RegisterUserUseCase registerUserUseCase(
            UserRepository userRepository,
            PasswordEncoderPort passwordEncoderPort
    ) {
        return new RegisterUserUseCaseImpl(userRepository, passwordEncoderPort);
    }

    @Bean
    public GetCurrentUserUseCase  getCurrentUserUseCase(UserRepository userRepository) {
        return new GetCurrentUserUseCaseImpl(userRepository);
    }
}
