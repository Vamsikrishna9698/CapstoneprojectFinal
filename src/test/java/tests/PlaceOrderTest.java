package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.Homepage;
import pages.checkoutpage;

public class PlaceOrderTest extends BaseTest {
    @Test
    public void testPlaceOrder() {

        Homepage home = new Homepage(driver);
        home.searchProduct("Tomato");
        home.addProductToCart();
        home.openCart();

        CartPage cart = new CartPage(driver);
        cart.proceedToCheckout();

        checkoutpage CheckOut = new checkoutpage(driver);
        CheckOut.ClickPlaceOrderButton();
        CheckOut.selectCountry("India");
        CheckOut.CheckAgreeButton();
        CheckOut.ClickProceedButton();
        String actualSource = driver.getPageSource(); //
      // 1. Capture the evaluation result into a boolean variable - True or false
        boolean isTextPresent = actualSource.contains("Thank you");
        System.out.println("Does the page contain 'Thank you'?: " + isTextPresent);
       //Assertion for validating all Thank you message
        Assert.assertTrue(isTextPresent, "Order confirmation page failed to load! Message 'Thank you' not found.");
    }
}