package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CartPage {
    WebDriver driver;

    //Cart dialog box

    @FindBy(css = ".cart-preview.active")
    WebElement cartItem;

    //Cart Item Quantity field
    @FindBy(css = ".quantity")
    WebElement CartItemsQuantity;

    @FindBy(xpath = "//button[text()='PROCEED TO CHECKOUT']")
    WebElement checkoutBtn;
    //checkout
    @FindBy(css = ".PROCEED TO CHECKOUT")
    WebElement CheckoutButton;

    // Locates all the product name text entries inside the cart overview table -
    //Table Created - On Table Product Name,
    @FindBy(xpath = "//p[@class='product-name']")
    List<WebElement> cartProducts;
    @FindBy(xpath = "//table[@class='cartTable']/tbody/tr")
    List<WebElement> tableRows;
    //Total Amount
    @FindBy(xpath = "//*[@id='root']/div/div/div/div/span[1]")
    WebElement totalAmountDisplay;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    // Method for Element present
    public boolean isItemPresent() {
        return cartItem.isDisplayed();
    }

    //Method for getting quantity on CartItems
    public String getCartItemsQuantity() {
        try {
            // Wait specifically for the text to NOT be empty
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(d -> !CartItemsQuantity.getText().trim().isEmpty());
            return CartItemsQuantity.getText();
        } catch (Exception e) {
            return "0";
        }
    }

    public void proceedToCheckout() {
        checkoutBtn.click();
    }

}
