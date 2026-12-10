package lk.clean.architecture.cart.api._domain.models;

import java.math.BigDecimal;
import java.util.*;

public class Cart {
    private static final int MAXIMUM_ALLOWED_QUANTITY = 100;
    private final UUID cartId;
    private final String currency;
    private List<CartItem> cartItems;

    /* __CONSTRUCTOR__ */

    public Cart(String currency) {
        this.cartId = UUID.randomUUID();
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Current currency cannot empty");
        }
        this.currency = currency.trim();
        this.cartItems = new ArrayList<CartItem>();
    }

    /* __GETTERS__ */

    public UUID getCartId() {
        return cartId;
    }

    public String getCurrency() {
        return currency;
    }

    public List<CartItemSnapshot> getCartItems() {
        return cartItems.stream()
                .map(items -> new CartItemSnapshot(
                        items.getProduct().getProductId(),
                        items.getProduct().getProductName(),
                        items.getProduct().getProductDescription(),
                        items.getQuantity(),
                        items.getProduct().getProductPrice(),
                        items.getProduct().isProductAvailable(),
                        items.calculateSubtotal()
                )).toList();
    }

    /* __PRIVATE_CONSTRUCTOR__ */

    private Cart(UUID cartId, String currency, List<CartItem> cartItems) {
        if(cartId == null) {
            throw new IllegalArgumentException("CartId cannot be null");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Current currency cannot empty");
        }
        if (cartItems == null) {
            throw new IllegalArgumentException("CartItems cannot be null");
        }
        this.cartId = cartId;
        this.currency = currency.trim();
        this.cartItems = new ArrayList<>(cartItems);
    }

    /* __FACTORY_METHOD__ */

    public static Cart reconstruct(UUID cartId, String currency, List<CartItem> cartItems) {
        return new Cart(cartId, currency, cartItems);
    }


    /* ------------------------------DOMAIN_LOGICS---------------------------------------*/


    /* __HELPER_METHODS__ */

    //item checking
    private CartItem checkItem(UUID productId) {
        return cartItems.stream()
                .filter(item -> item.getProduct().getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("There is no item to be found!"));
    }

    //check currency
    private boolean currencyCheck(CartItem cartItem) {
        return cartItem.getProduct().getProductPrice().currency().equals(this.currency);
    }

    //get total quantity of cart
    private boolean isCartQuantityExceeded(int newQuantity) {


        return cartItems.stream()
                .map(item -> item.getQuantity())
                .reduce(0, (Q1, Q2) -> Q1 + Q2) + newQuantity > MAXIMUM_ALLOWED_QUANTITY;

    }

    //add item
    private void addNewItem(CartItem newItem) {
        if (newItem == null) {
            throw new IllegalArgumentException("Items cannot be empty!");
        }
        //check currency
        if (!currencyCheck(newItem)) {
            throw new IllegalStateException("Invalid currency!");
        }

        this.cartItems.add(newItem);
    }


    /* __PUBLIC_METHODS__ */


    //add items without duplicates
    public void addItem(CartItem newItem) {
        if (newItem == null) {
            throw new IllegalArgumentException("Items cannot be empty!");
        }
        //check product availability
        if (!newItem.getProduct().isProductAvailable()) {
            throw new IllegalArgumentException("Product is not available!");
        }
        //check currency
        if (!currencyCheck(newItem)) {
            throw new IllegalStateException("Invalid currency!");
        }
        //check cart quantity is exceeded
        if (isCartQuantityExceeded(newItem.getQuantity())) {
            throw new IllegalStateException("Quantity exceeded!");
        }

        //check product existence
        CartItem existingItem = cartItems.stream()
                .filter(item -> item.getProduct().getProductId().equals(newItem.getProduct().getProductId()))
                .findFirst().orElse(null);

        //call and cartItem quantity mutate method else add new item to array
        if (existingItem != null) {
            //check existing item price == current item price
            boolean checkPriceChanges = existingItem.getProduct().getProductPrice().equals(newItem.getProduct().getProductPrice());
            if (!checkPriceChanges) {
                throw new IllegalStateException("Invalid product price!");
            }

            existingItem.incrementQuantity(newItem.getQuantity());
        } else {
            addNewItem(newItem);
        }
    }

    //remove an item
    public void removeItem(UUID productId) {
        if (productId == null) {
            throw new IllegalArgumentException("There is no item to be removed!");
        }
        //check item existence through helper method
        CartItem existingItem = checkItem(productId);

        //remove item from the list
        cartItems.remove(existingItem);
    }

    // replace quantity
    public void replaceExistingQuantity(UUID productId, int newQuantity) {

        if (productId == null) {
            throw new IllegalArgumentException("Required fields cannot be empty!");
        }

        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero!");
        }

        // Check item existence
        CartItem existingItem = checkItem(productId);

        // Get current cart quantity
        int currentTotal = cartItems.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();

        // Calculate total quantity after replacement
        int newTotal = currentTotal - existingItem.getQuantity() + newQuantity;

        // Check cart quantity limit
        if (newTotal > MAXIMUM_ALLOWED_QUANTITY) {
            throw new IllegalStateException("Quantity exceeded!");
        }

        // Replace existing quantity
        existingItem.replaceQuantity(newQuantity);
    }

    //calculate total
    public Money calculateTotal() {
        //total calculation
        BigDecimal totalAmount = cartItems.stream()
                .map(item -> item.getProduct().getProductPrice().amount().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        return new Money(totalAmount, this.currency);
    }

    //clear cart
    public void clearCart() {
        cartItems.clear();
    }

    //check cart it empty
    public boolean isCartEmpty() {
        return cartItems.isEmpty();
    }
}