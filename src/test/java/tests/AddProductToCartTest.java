package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.Homepage;

public class AddProductToCartTest extends BaseTest {
    //Test Case 2

    @Test
    public void testAddProductToCart() {
        Homepage home = new Homepage(driver);
        home.searchProduct("Cucumber");
        home.addProductToCart();
        home.openCart();

        CartPage cart = new CartPage(driver);
        boolean isItemInCart = cart.isItemPresent();
        System.out.println("Assertion Value [isItemPresent]: " + isItemInCart);
        //Assertion for validating the added product
        Assert.assertTrue(isItemInCart, "ERROR: Carrot was not found in the cart!");

        String actualQty = cart.getCartItemsQuantity();
        //Assertion for validating the added product quantity
        Assert.assertNotNull(actualQty, "Quantity element was not found on the page!");
        Assert.assertTrue(actualQty.contains("1"), "mismatch! Expected 1 but found: " + actualQty);
        System.out.println("SUCCESS: Quantity is exactly 1.");
    }
}