package lk.clean.architecture.cart.api.infrastructure.persistence.persistenceMappers;

import lk.clean.architecture.cart.api._domain.models.*;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.CartEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.CartItemEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.ProductEntity;
import lk.clean.architecture.cart.api.infrastructure.persistence.entities.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersistenceMapper {

    /* __CART__ */

    //domain model to entity
    @Mapping(target = "cartItems", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    CartEntity toCartEntity(Cart cart);

    //cart to domain model
    default Cart toCartDomainModel(CartEntity cartEntity, List<CartItem> cartItems){
        if(cartEntity == null){
            return null;
        }
        return Cart.reconstruct(
                cartEntity.getCartId(),
                cartEntity.getCurrency(),
                cartItems
        );
    }

    /* __CART_ITEM__ */

    //domain to entity
    @Mapping(target = "cartItemId", ignore = true)
    @Mapping(source = "cartItem.product.productId", target = "productId")
    @Mapping(source = "cartItem.quantity", target = "quantity")
    @Mapping(target = "cart", ignore = true)
    CartItemEntity toCartItemEntity(CartItem cartItem);

    //snapshot to entity
    @Mapping(target = "cartItemId", ignore = true)
    @Mapping(target = "productId", source = "productId")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "cart", ignore = true)
    CartItemEntity toCartItemEntity(CartItemSnapshot cartItemSnapshot);

    /* __PRODUCT__ */

    //domain to entity
    @Mapping(source = "productId", target = "productId")
    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "productDescription", target = "productDescription")
    @Mapping(source = "productPrice.amount", target = "priceAmount")
    @Mapping(source = "productPrice.currency", target = "priceCurrency")
    @Mapping(source = "productAvailable", target = "available")
    ProductEntity toProductEntity(Product product);

    //entity to domain model
    default Product toProductDomainModel(ProductEntity productEntity){
        if(productEntity == null){
            return null;
        }
        Money money = new Money(
                productEntity.getPriceAmount(),
                productEntity.getPriceCurrency()
        );
        return Product.reconstruct(
                productEntity.getProductId(),
                productEntity.getProductName(),
                productEntity.getProductDescription(),
                money,
                productEntity.isAvailable()
        );
    }






    /* __USER__ */

    // domain model to entity
    @Mapping(source = "userId", target = "userId")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "passwordHash", target = "passwordHash")
    @Mapping(source = "active", target = "active")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserEntity toUserEntity(User user);

    // entity to domain model
    default User toUserDomainModel(UserEntity userEntity) {
        if (userEntity == null) {
            return null;
        }
        return User.reconstruct(
                userEntity.getUserId(),
                userEntity.getEmail(),
                userEntity.getPasswordHash(),
                userEntity.getRole(),
                userEntity.isActive()
        );
    }

}
