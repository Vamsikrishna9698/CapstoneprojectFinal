package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Homepage;

public class AddMultipleProductsTest extends BaseTest {
    @Test
    public void testAddMultipleProducts() {
        Homepage home = new Homepage(driver);
        // ADD MULTIPLE PRODUCTS
        home.addProductToCart("Brinjal"); // Search name and added to cart
        home.addProductToCart("Cucumber"); // Search name and added to cart
        // OPEN CART
        home.openCart();
        // VALIDATION
        Assert.assertTrue(driver.getPageSource().contains("Brinjal"));
        Assert.assertTrue(driver.getPageSource().contains("Cucumber"));
        System.out.println("Successfully added multiple products");
    }
}
