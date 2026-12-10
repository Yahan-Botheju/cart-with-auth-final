package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.cart.commands.*;
import lk.clean.architecture.cart.api.application.records.cart.results.*;
import lk.clean.architecture.cart.api.application.records.separation_results.CartItemSnapshotResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.AddItemToCartRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.CreateCartRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.UpdateCartItemQuantityRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CartWebMapperTest {

    //inject mappers
    private CartWebMapperImpl cartWebMapper;
    private CartMoneyMapper cartMoneyMapper;

    @BeforeEach
    void setUp() {
        cartMoneyMapper = Mappers.getMapper(CartMoneyMapper.class);
        cartWebMapper = (CartWebMapperImpl) Mappers.getMapper(CartWebMapper.class);

        //inject cart money mapper to cart-web-mapper
        ReflectionTestUtils.setField(cartWebMapper, "cartMoneyMapper", cartMoneyMapper);
    }

    /* __CREATE_CART__ */

    //test req-dto to create-cart-command
    @Test
    void shouldMapToCreateCartCommand() {
        //create req-dto obj
        CreateCartRequestDTO requestDTO = new CreateCartRequestDTO();
        //set req-value
        requestDTO.setCurrency("LKR");

        //map to use-case
        CreateCartCommand command = cartWebMapper.toCreateCartCommand(requestDTO);

        //expectations
        assertNotNull(command, "Command should not be null");
        assertEquals("LKR", command.currency(), "Currencies should be LKR");
    }

    //test result to response-dto
    @Test
    void shouldMapToCreateCartResponseDTO() {
        //mock result class
        UUID cartId = UUID.randomUUID();
        CreateCartResult result = new CreateCartResult(cartId, "LKR", true);

        //to response
        CreateCartResponseDTO responseDTO = cartWebMapper.toCreateCartResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "Response Obj should not be null");
        assertEquals(cartId, responseDTO.getCartId(), "cart ID should be the same");
        assertEquals("LKR", responseDTO.getCurrency(), "Currency should be LKR");
        assertTrue(responseDTO.isCartEmpty(), "Cart should be empty");
    }

    /* __ADD_ITEM_TO_CART__ */

    //requestDTO to command
    @Test
    void shouldMapToAddItemToCartCommand() {
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 2;

        //set mock values to requestDTO
        AddItemToCartRequestDTO requestDTO = new AddItemToCartRequestDTO();
        requestDTO.setProductId(productId);
        requestDTO.setQuantity(quantity);

        //mapping
        AddItemToCartCommand command = cartWebMapper.toAddItemToCartCommand(cartId, requestDTO);

        //expectations
        assertNotNull(command);
        assertEquals(cartId, command.cartId(), "Cart id should be the same as the one given");
        assertEquals(productId, command.productId(), "Product id should be the same as the one given");
        assertEquals(2, command.quantity(), "Quantity should be the same as the one given");
    }

    //test result to response
    @Test
    void shouldMapToAddItemToCartResponseDTO() {
        //mock values
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 2;
        MoneyResult subtotal = new MoneyResult(new BigDecimal("200.00"), "LKR");

        //set mock values to separation class
        AddItemToCartResult result = new AddItemToCartResult(cartId, productId, quantity, subtotal);

        //to responseDTO
        AddItemToCartResponseDTO responseDTO = cartWebMapper.toAddItemToCartResponseDTO(result);

        //expectations-responses
        assertNotNull(responseDTO, "Response Obj should not be null");
        assertEquals(cartId, responseDTO.getCartId(),  "Cart id should be the same as the one given");
        assertEquals(productId, responseDTO.getProductId(),   "Product id should be the same as the one given");
        assertEquals(2, responseDTO.getQuantity(), "Quantity should be 2");
        assertNotNull(responseDTO.getSubtotal(), "Sub total should be 200");
        assertEquals(new BigDecimal("200.00"), responseDTO.getSubtotal().getAmount(), "Sub total should be 200");
        assertEquals("LKR", responseDTO.getSubtotal().getCurrency(), "Currency should be LKR");
    }

    /* __GET_CART__ */

    //test cart-request
    @Test
    void shouldMapToGetCartCommand() {
        UUID cartId = UUID.randomUUID();

        //mapping
        GetCartCommand command = cartWebMapper.toGetCartCommand(cartId);

        //expectations
        assertNotNull(command);
        assertEquals(cartId, command.cartId());
    }

    //test get-cart to response
    @Test
    void shouldMapToGetCartResponseDTO() {
        //mock cart values
        UUID cartId = UUID.randomUUID();
        String currency = "LKR";
        boolean isCartEmpty = false;

        //mock product values
        UUID productId = UUID.randomUUID();
        String productName = "Test-ProductName";
        String productDescription = "Test-ProductDescription";
        int quantity = 2;
        MoneyResult unitPrice = new MoneyResult(new BigDecimal("200.00"), "LKR");
        boolean available = true;
        MoneyResult subtotal = new MoneyResult(new BigDecimal("400.00"), "LKR");

        List<CartItemSnapshotResult> cartItemSnapshotResults = List.of(
                new CartItemSnapshotResult(
                        productId,
                        productName,
                        productDescription,
                        quantity,
                        unitPrice,
                        available,
                        subtotal
                )
        );

        MoneyResult totalPrice = new MoneyResult(new BigDecimal("400.00"), currency);

        //set values result class
        GetCartResult result = new GetCartResult(
                cartId,
                currency,
                cartItemSnapshotResults,
                totalPrice,
                isCartEmpty
        );

        //Mapper call
        GetCartResponseDTO responseDTO = cartWebMapper.toGetCartResponseDTO(result);

        //expectations
        assertNotNull(responseDTO);
        assertEquals(cartId, responseDTO.getCartId(), "Cart id should be the same as the one given");
        assertEquals("LKR", responseDTO.getCurrency(), "Currency should be LKR");
        assertEquals(1, responseDTO.getCartItemSnapshotDTOS().size(), "Cart size should be 1");
        assertNotNull(responseDTO.getTotal(), "Total should not be empty");
        assertEquals(new BigDecimal("400.00"), responseDTO.getTotal().getAmount(), "Total amount should be 400");
        assertEquals("LKR", responseDTO.getCurrency(), "Currency should be LKR");
        assertFalse(responseDTO.isCartEmpty());
    }

    /* __UPDATE_CART_ITEM_QUANTITY__ */


    //test update-cart requestDTO to use-case command
    @Test
    void shouldMapToUpdateCartItemQuantityCommand() {
        //mock inputs
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 3;

        //set values to requestDTO
        UpdateCartItemQuantityRequestDTO requestDTO = new UpdateCartItemQuantityRequestDTO();
        requestDTO.setQuantity(quantity);

        //requestDTO to command mapping
        UpdateCartItemQuantityCommand command =
                cartWebMapper.toUpdateCartItemQuantityCommand(cartId, productId, requestDTO);

        //expectations
        assertNotNull(command, "command obj should not be null");
        assertEquals(cartId, command.cartId(), "Both cart IDs should be the same as the one given");
        assertEquals(productId, command.productId(),  "Product id should be the same as the one given");
        assertEquals(3, command.quantity(), "Quantity should be 3");
    }

    //test update-cart-item-quantity result to response
    @Test
    void shouldMapToUpdateCartItemQuantityResponseDTO() {
        //mock inputs
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        MoneyResult subtotal = new MoneyResult(new BigDecimal("300.00"), "LKR");

        //set to result
        UpdateCartItemQuantityResult result = new UpdateCartItemQuantityResult(cartId, productId, 3, subtotal);

        //mapping
        UpdateCartItemQuantityResponseDTO responseDTO =
                cartWebMapper.toUpdateCartItemQuantityResponseDTO(result);

        //exceptions
        assertNotNull(responseDTO, "ResponseDTO obj should not be null");
        assertEquals(cartId, responseDTO.getCartId(),  "Both cart IDs should be the same as the one given");
        assertEquals(productId, responseDTO.getProductId(),   "Product id should be the same as the one given");
        assertEquals(3, responseDTO.getQuantity(),  "Quantity should be 3");
        assertNotNull(responseDTO.getSubtotal(),  "Subtotal should not be null");
        assertEquals(new BigDecimal("300.00"), responseDTO.getSubtotal().getAmount(),  "Subtotal amount should be 300");
        assertEquals("LKR", responseDTO.getSubtotal().getCurrency(),  "Currency should be LKR");
    }


    /* __REMOVE_ITEM_FROM_CART__ */


    //test remove item from cart request to command
    @Test
    void shouldMapToRemoveItemFromCartCommand() {
        //mock request values
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();

        //mapping
        RemoveItemFromCartCommand command = cartWebMapper.toRemoveItemFromCartCommand(cartId, productId);

        //expectations
        assertNotNull(command,  "command obj should not be null");
        assertEquals(cartId, command.cartId(),  "Both cart IDs should be the same as the one given");
        assertEquals(productId, command.productId(),   "Product id should be the same as the one given");
    }

    //test result to response mapping
    @Test
    void shouldMapToRemoveItemFromCartResponseDTO() {
        //mock return values
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        boolean isCartEmpty = true;

        //set values to result
        RemoveItemFromCartResult result = new RemoveItemFromCartResult(
                cartId,
                productId,
                isCartEmpty
        );

        //mapping
        RemoveItemFromCartResponseDTO responseDTO = cartWebMapper.toRemoveItemFromCartResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "ResponseDTO obj should not be null");
        assertEquals(cartId, responseDTO.getCartId(), "Both cart IDs should be the same as the one given");
        assertEquals(result.removedProductId(), responseDTO.getRemovedProductId(), "Product id should be the same as the one given");
    }


    /* __CLEAR_CART__ */


    //test clear cart request to command
    @Test
    void shouldMapToClearCartCommand() {
        //mock id
        UUID cartId = UUID.randomUUID();

        //mapping
        ClearCartCommand command = cartWebMapper.toClearCartCommand(cartId);

        //expectations
        assertNotNull(command,  "command obj should not be null");
        assertEquals(cartId, command.cartId(),  "Both cart IDs should be the same as the one given");
    }

    //test clear cart result to response
    @Test
    void shouldMapToClearCartResponseDTO() {
        UUID cartId = UUID.randomUUID();
        boolean cartEmpty = false;

        ClearCartResult result = new ClearCartResult(cartId, cartEmpty);

        ClearCartResponseDTO responseDTO = cartWebMapper.toClearCartResponseDTO(result);

        assertNotNull(responseDTO,  "ResponseDTO obj should not be null");
        assertEquals(cartId, responseDTO.getCartId(),  "Both cart IDs should be the same as the one given");
        assertEquals(cartEmpty, responseDTO.isCartEmpty(), "Cart empty should be true");
    }
}
