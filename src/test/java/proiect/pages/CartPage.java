package proiect.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/// Pagina cosului de cumparaturi.
public class CartPage extends BasePage {

    public By cartLoadedIndicator = By.cssSelector("[data-test='cart-total']");
    public By cartRows   = By.cssSelector("[data-test='product-quantity']");
    public By cartTotal  = By.cssSelector("[data-test='cart-total']");
    public By proceedBtn = By.cssSelector("[data-test='proceed-1']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(cartLoadedIndicator);
    }

    public int itemCount() {
        return findAll(cartRows).size();
    }

    public String getTotal() {
        return getText(cartTotal);
    }

    public void proceedToCheckout() {
        click(proceedBtn);
    }
}
