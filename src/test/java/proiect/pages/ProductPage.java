package proiect.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/// Pagina de detalii a unui produs.
public class ProductPage extends BasePage {

    public By productName  = By.cssSelector("[data-test='product-name']");
    public By productPrice = By.cssSelector("[data-test='unit-price']");
    public By quantityInput = By.cssSelector("[data-test='quantity']");
    public By addToCartBtn = By.cssSelector("[data-test='add-to-cart']");
    public By cartBadge    = By.cssSelector("[data-test='cart-quantity']");
    public By cartNav      = By.cssSelector("[data-test='nav-cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(productName);
    }

    public String getName() {
        return getText(productName);
    }

    public double getPrice() {
        return Double.parseDouble(getText(productPrice).replace("$", "").trim());
    }

    public void setQuantity(int qty) {
        insertText(quantityInput, String.valueOf(qty));
    }

    public void addToCart() {
        click(addToCartBtn);
        /// asteapta ca badge-ul cosului sa devina vizibil dupa adaugare
        waitForVisible(cartBadge);
    }

    public int getCartBadge() {
        try {
            return Integer.parseInt(getText(cartBadge));
        } catch (Exception e) {
            return 0;
        }
    }

    public void goToCart() {
        click(cartNav);
    }
}
