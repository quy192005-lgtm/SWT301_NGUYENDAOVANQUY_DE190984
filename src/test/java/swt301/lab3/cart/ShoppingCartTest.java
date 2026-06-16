package swt301.lab3.cart;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void addItemShouldIncreaseTotalPrice() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);

        assertEquals(100.0, cart.getTotalPrice());
        assertEquals(1, cart.getItemCount());
    }

    @Test
    void applyDiscountShouldUpdateTotalPrice() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);
        cart.applyDiscount(0.1);

        assertEquals(90.0, cart.getTotalPrice());
    }

    @Test
    void removeItemShouldDecreaseTotalPrice() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);

        boolean removed = cart.removeItem("Book");

        assertTrue(removed);
        assertEquals(0.0, cart.getTotalPrice());
        assertEquals(0, cart.getItemCount());
    }

    @Test
    void removeItemShouldReturnFalseWhenItemDoesNotExist() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);

        boolean removed = cart.removeItem("Pen");

        assertFalse(removed);
        assertEquals(100.0, cart.getTotalPrice());
    }

    @Test
    void removeItemShouldUseDiscountedTotalAfterDiscount() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);
        cart.applyDiscount(0.1);

        boolean removed = cart.removeItem("Book");

        assertTrue(removed);
        assertEquals(0.0, cart.getTotalPrice());
    }

    @Test
    void removeItemShouldIgnoreCaseAndTrimName() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem(" Book ", 50.0, 2);

        boolean removed = cart.removeItem("book");

        assertTrue(removed);
        assertEquals(0.0, cart.getTotalPrice());
    }

    @Test
    void checkoutShouldClearCart() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);
        cart.checkout();

        assertEquals(0.0, cart.getTotalPrice());
        assertEquals(0, cart.getItemCount());
    }

    @Test
    void addItemShouldThrowExceptionWhenNameIsEmpty() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addItem("", 50.0, 2));
    }

    @Test
    void addItemShouldThrowExceptionWhenPriceIsNegative() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addItem("Book", -50.0, 2));
    }

    @Test
    void addItemShouldThrowExceptionWhenQuantityIsInvalid() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addItem("Book", 50.0, 0));
    }

    @Test
    void applyDiscountShouldThrowExceptionWhenPercentIsInvalid() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Book", 50.0, 2);

        assertThrows(IllegalArgumentException.class, () -> cart.applyDiscount(1.5));
    }

    @Test
    void addItemShouldThrowExceptionWhenPriceIsNotFinite() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addItem("Book", Double.NaN, 2));
    }
}
