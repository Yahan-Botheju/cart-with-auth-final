package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.cart.results.AddItemToCartResult;
import lk.clean.architecture.cart.api.application.records.cart.results.GetCartResult;
import lk.clean.architecture.cart.api.application.records.cart.results.UpdateCartItemQuantityResult;
import lk.clean.architecture.cart.api.application.records.separation_results.CartItemSnapshotResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.AddItemToCartResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.GetCartResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.UpdateCartItemQuantityResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records.CartItemSnapshotDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records.CartMoneyResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartMoneyMapperTest {

    //inject required dependencies
    private CartMoneyMapper cartMoneyMapper;

    @BeforeEach
    void setUp() {
        cartMoneyMapper = Mappers.getMapper(CartMoneyMapper.class);
    }

    //test money result to responseDTO
    @Test
    void shouldMapMoneyResultToCartMoneyResponseDTO() {
        MoneyResult moneyResult = new MoneyResult(new BigDecimal("1500.00"), "LKR");

        //mapping
        CartMoneyResponseDTO moneyResponseDTO = cartMoneyMapper.toMoney(moneyResult);

        //expectations
        assertNotNull(moneyResponseDTO, "Object should not be null");
        assertEquals(new BigDecimal("1500.00"), moneyResponseDTO.getAmount(), "Amount should be 1500");
        assertEquals("LKR", moneyResponseDTO.getCurrency(), "Currency should be LKR");
    }

    //test snapshot result to dto
    @Test
    void shouldMapCartItemSnapshotResultToDTO() {
        //mock inputs
        UUID productId = UUID.randomUUID();
        String productName = "Test-ProductName";
        String productDescription = "Test-ProductDescription";
        int quantity = 2;
        MoneyResult unitPrice = new MoneyResult(new BigDecimal("500.00"), "LKR");
        boolean isAvailable = true;
        MoneyResult totalPrice = new MoneyResult(new BigDecimal("1000.00"), "LKR");

        //set values to record class
        CartItemSnapshotResult snapshotResult = new CartItemSnapshotResult(
                productId,
                productName,
                productDescription,
                quantity,
                unitPrice,
                isAvailable,
                totalPrice
        );

        //mapping
        CartItemSnapshotDTO cartSnapShotDto = cartMoneyMapper.toCartItemSnapshotDTO(snapshotResult);

        //expectations
        assertNotNull(cartSnapShotDto, "Object should not be null");
        assertEquals(productId, cartSnapShotDto.getProductId(), "Product ID should be the same as the one provided");
        assertEquals("Test-Item", cartSnapShotDto.getProductName(),  "Product name should be the same as the one provided");
        assertEquals(2, cartSnapShotDto.getQuantity(), "Quantity should be 2");
        assertEquals(new BigDecimal("500.00"), cartSnapShotDto.getUnitPrice().getAmount(), "Unit price should be 500.00");
        assertEquals(new BigDecimal("1000.00"), cartSnapShotDto.getSubTotal().getAmount(), "Sub total amount should be 1000.00");
    }

    //test AddItemCartResult to addItemCartResponseDTO money mapping
    @Test
    void shouldMapAddItemToCartMoneyMap() {
        //mock inputs
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 2;
        MoneyResult subtotal = new MoneyResult(new BigDecimal("200.00"), "LKR");

        //set values to result obj
        AddItemToCartResult result = new AddItemToCartResult(cartId, productId, quantity, subtotal);

        //mappings
        AddItemToCartResponseDTO cartResponseDTO = cartMoneyMapper.addItemToCart_MoneyMap(result);

        //expectations
        assertNotNull(cartResponseDTO, "Object should not be null");
        assertEquals(cartId, cartResponseDTO.getCartId(),  "Cart ID should be the same as the one provided");
        assertEquals(productId, cartResponseDTO.getProductId(),   "Product ID should be the same as the one provided");
        assertEquals(2, cartResponseDTO.getQuantity(),  "Quantity should be 2");
        assertEquals(new BigDecimal("200.00"), cartResponseDTO.getSubtotal().getAmount(),  "Sub total amount should be 2000.00");
        assertEquals("LKR", cartResponseDTO.getSubtotal().getCurrency(), "Currency should be LKR");
    }

    //get cart result to response
    @Test
    void shouldMapGetCartMoneyMap() {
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

        GetCartResult result = new GetCartResult(cartId, currency, cartItemSnapshotResults, subtotal, isCartEmpty);

        //mapping
        GetCartResponseDTO cartResponseDTO = cartMoneyMapper.toCart_MoneyMap(result);

        //expectations
        assertNotNull(cartResponseDTO, "Mapped GetCartResponseDTO should not be null");
        assertEquals(cartId, cartResponseDTO.getCartId(), "Cart ID should match");
        assertEquals(currency, cartResponseDTO.getCurrency(), "Currency should match");
        assertEquals(isCartEmpty, cartResponseDTO.isCartEmpty(), "Cart empty flag should match");
        assertNotNull(cartResponseDTO.getTotal(), "Total money should not be null");
        assertEquals(new BigDecimal("400.00"), cartResponseDTO.getTotal().getAmount(), "Total amount should match");
        assertEquals(currency, cartResponseDTO.getTotal().getCurrency(), "Total currency should match");
        assertNotNull(cartResponseDTO.getCartItemSnapshotDTOS(), "Cart item list should not be null");
        assertEquals(1, cartResponseDTO.getCartItemSnapshotDTOS().size(), "Cart item count should be 1");
        CartItemSnapshotDTO itemDTO = cartResponseDTO.getCartItemSnapshotDTOS().get(0);
        assertEquals(productId, itemDTO.getProductId(), "Product ID should match");
        assertEquals(productName, itemDTO.getProductName(), "Product name should match");
        assertEquals(productDescription, itemDTO.getProductDescription(), "Product description should match");
        assertEquals(quantity, itemDTO.getQuantity(), "Quantity should match");
        assertEquals(available, itemDTO.isAvailable(), "Availability should match");
        assertNotNull(itemDTO.getUnitPrice(), "Unit price should not be null");
        assertEquals(new BigDecimal("200.00"), itemDTO.getUnitPrice().getAmount(), "Unit price amount should match");
        assertNotNull(itemDTO.getSubTotal(), "Item subtotal should not be null");
        assertEquals(new BigDecimal("400.00"), itemDTO.getSubTotal().getAmount(), "Item subtotal amount should match");
    }


    //test update-cartItem-quantity-result to response Money map
    @Test
    void shouldMapUpdateCartItemQuantityMoneyMap() {
        //mock inputs
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 4;
        MoneyResult subtotal = new MoneyResult(new BigDecimal("400.00"), "LKR");

        UpdateCartItemQuantityResult result = new UpdateCartItemQuantityResult(
                cartId, productId, quantity, subtotal);

        //mappings
        UpdateCartItemQuantityResponseDTO updateCartItemQuantityResponseDTO = cartMoneyMapper.updateCartItemQuantity_MoneyMap(result);

        //expectations
        assertNotNull(updateCartItemQuantityResponseDTO, "Mapped UpdateCartItemQuantityResponseDTO should not be null");
        assertEquals(cartId, updateCartItemQuantityResponseDTO.getCartId(),  "Cart ID should be the same as the one provided");
        assertEquals(productId, updateCartItemQuantityResponseDTO.getProductId(),  "Product ID should be the same as the one provided");
        assertEquals(4, updateCartItemQuantityResponseDTO.getQuantity(), "Quantity should be 4");
        assertEquals(new BigDecimal("400.00"), updateCartItemQuantityResponseDTO.getSubtotal().getAmount(), "Subtotal should be 400");
        assertEquals("LKR", updateCartItemQuantityResponseDTO.getSubtotal().getCurrency(),  "Subtotal currency should be LKR");
    }
}
