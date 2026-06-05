package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest{
    @Test
    public void testNavigationTest () {
        String expectedUrl = driver.getCurrentUrl();
        driver.navigate().to("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        // Assertion
        Assert.assertEquals(driver.getCurrentUrl(),
                "https://rahulshettyacademy.com/seleniumPractise/#/offers");
        System.out.println("Test Navigation successfully completed");
    }
}

