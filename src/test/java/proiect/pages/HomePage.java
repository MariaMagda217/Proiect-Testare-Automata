package proiect.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

import java.util.List;

/// Pagina principala a magazinului - cautare, sortare, deschidere produs.
public class HomePage extends BasePage {

    public By searchInput = By.cssSelector("[data-test='search-query']");
    public By searchSubmit = By.cssSelector("[data-test='search-submit']");
    public By searchReset = By.cssSelector("[data-test='search-reset']");
    public By sortSelect = By.cssSelector("[data-test='sort']");
    public By signInLink = By.cssSelector("[data-test='nav-sign-in']");
    public By productCards = By.cssSelector("[data-test^='product-']");
    public By productNames = By.cssSelector("h5[data-test='product-name']");
    public By productPrices = By.cssSelector("span[data-test='product-price']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToSignIn() {
        click(signInLink);
    }

    public void search(String query) {
        insertText(searchInput, query);
        click(searchSubmit);
    }

    public void resetSearch() {
        if (isDisplayed(searchReset)) {
            click(searchReset);
            try {
                wait.until(ExpectedConditions
                        .invisibilityOfElementLocated(searchReset));
            } catch (TimeoutException e) {
                Reporter.log(e.getLocalizedMessage());
            }
        }
    }

    public void sortBy(String value) {
        WebElement select = waitForVisible(sortSelect);
        String beforeFirst = "";
        List<WebElement> before = driver.findElements(productNames);
        if (!before.isEmpty()) {
            beforeFirst = before.getFirst().getText();
        }
        new Select(select).selectByValue(value);
        final String copyBeforeFirst = beforeFirst;
        try {
            wait.until(d -> {
                List<WebElement> after = d.findElements(productNames);
                if (after.isEmpty()) return false;
                String firstNow = after.getFirst().getText();
                return !firstNow.equals(copyBeforeFirst);
            });
        } catch (TimeoutException ignored) {
            Reporter.log(ignored.getLocalizedMessage());
        }
    }

    public int productCount() {
        return findAll(productCards).size();
    }

    public List<String> getProductNames() {
        return findAll(productNames).stream().map(WebElement::getText).toList();
    }

    public List<Double> getProductPrices() {
        return findAll(productPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .toList();
    }

    public void openFirstProduct() {
        findAll(productCards).getFirst().click();
    }
}
