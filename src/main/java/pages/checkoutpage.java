package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class checkoutpage {
    WebDriver driver;

    By promoCodeBox = By.cssSelector(".promoCode");
    By applyBtn = By.xpath("//button[@class= 'promoBtn']");

    @FindBy(xpath = "//button[text() = 'Place Order']")
    WebElement PlaceOrder;

    @FindBy(css = "div.products select")
    WebElement DropDown;

    @FindBy(css = "input[type='checkbox']")
    WebElement CheckAgree;

    @FindBy(xpath = "//button[//text() = 'Proceed']")
    WebElement Proceed;


    public checkoutpage(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
        }

    public boolean isOrderPlaced() {
        return driver.getPageSource().contains("Thank you");
    }

    public void enterPromoCode(String code) {
        driver.findElement(promoCodeBox).sendKeys(code);
    }

    public void clickApply() {
        driver.findElement(applyBtn).click();

    }
    public void ClickPlaceOrderButton() {
        // 2. Wait for the element dynamically using your utility before clicking
        Utils.Wait.waitForElementVisible(driver,PlaceOrder , 10);
        PlaceOrder.click();
    }
    public void selectCountry(String countryName) {
        // 3. Wait for visibility using utility, then wrap it inside the Select element
        Utils.Wait.waitForElementVisible(driver, DropDown, 10);
        Select select = new Select(DropDown);
        select.selectByVisibleText(countryName);
    }

    public void CheckAgreeButton() {
        // 4. Using your utility to handle standard conditional checking safely
        Utils.Wait.waitForElementVisible(driver, CheckAgree, 10).click();
    }

    public void ClickProceedButton() {
        // 5. Clean one-liner method chaining technique
        Utils.Wait.waitForElementVisible(driver, Proceed, 10).click();
    }
}
