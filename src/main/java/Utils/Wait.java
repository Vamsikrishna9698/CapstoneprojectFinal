package Utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wait {

    WebDriver driver;
    WebDriverWait wait;

    public Wait(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

//    // Visible element
    public WebElement visible(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

     //Clickable element
    public WebElement clickable(By locator) {

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForElementVisible(WebDriver driver, WebElement element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Notice we use ExpectedConditions.visibilityOf(element) here
        // instead of visibilityOfElementLocated(By locator)
        return wait.until(ExpectedConditions.visibilityOf(element));
    }
}