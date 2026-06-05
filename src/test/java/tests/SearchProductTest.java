package tests;


import Utils.Wait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Homepage;

public class SearchProductTest extends BaseTest {
    //Test case 1
    @Test
    public void testSearchProduct() {
        Homepage home = new Homepage(driver);
        Wait wait = new Wait(driver);
        home.searchProduct("Brocolli");
        home.getFirstProductElement();
        String productName = home.getFirstProductName();
        System.out.println("Product Name = " + productName);
        Assert.assertTrue(productName.contains("Brocolli"));
    }
}
