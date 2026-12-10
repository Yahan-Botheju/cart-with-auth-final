package lk.clean.architecture.cart.api.application.usecase.cart;

import lk.clean.architecture.cart.api._domain.models.Cart;
import lk.clean.architecture.cart.api._domain.repositories.CartRepository;
import lk.clean.architecture.cart.api.application.records.cart.commands.CreateCartCommand;
import lk.clean.architecture.cart.api.application.records.cart.results.CreateCartResult;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public class CreateCartUseCaseImpl implements CreateCartUseCase {

    //inject required dependencies
    private final CartRepository cartRepository;

    public CreateCartUseCaseImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    //create new cart
    @Override
    public CreateCartResult createCart(CreateCartCommand createCartCommand) {
        //create cart model
        Cart createNewCart = new Cart(createCartCommand.currency());
        //save
        Cart savedCart = cartRepository.save(createNewCart);

        return new CreateCartResult(
                savedCart.getCartId(),
                savedCart.getCurrency(),
                savedCart.isCartEmpty()
        );
    }
}
