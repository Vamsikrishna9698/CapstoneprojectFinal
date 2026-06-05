package pages;

import Utils.Wait;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class Homepage {

    WebDriver driver;
    Wait wait;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        this.wait = new Wait(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".search-keyword")
    WebElement searchBox;

    @FindBy(css = ".product")
    List<WebElement> productCards;

    @FindBy(css = "div[class='product-action']")
    WebElement ButtonAddToCart;

    @FindBy(css = ".cart-icon")
    WebElement cartIcon;

    @FindBy(css = ".chkAgree")
    WebElement chkAgree;

    @FindBy(css = ".product-name")
    WebElement productNames;

    @FindBy(css="div[class='product-action']")
    WebElement productAction;


//Methods
    public void searchProduct(String product) {
        Utils.Wait.waitForElementVisible(driver, searchBox, 10);
        searchBox.clear();
        searchBox.sendKeys(product);
    }

    public void addProductToCart(String productName) {
        for (WebElement product : productCards) {
            if (product.getText().toLowerCase().contains(productName.toLowerCase())) {
                product.findElement(By.cssSelector("button")).click();
                return;
            }
        }
        throw new RuntimeException("Product NOT found: " + productName);
    }

    public void openCart() {
       // wait.clickable(cartIcon).click();
        Utils.Wait.waitForElementVisible(driver,cartIcon, 10);
        cartIcon.click();
    }
    public String getFirstProductName() {
        return productCards.get(0).findElement(By.cssSelector(".product-name")).getText();
    }

    public WebElement getFirstProductElement() {
        Utils.Wait.waitForElementVisible(driver, productNames, 10);
        return productNames;
    }

    public void addProductToCart() {
        productAction.click();
    }

}