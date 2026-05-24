package proiect.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import proiect.data.TestData;

/// Pagina de checkout: sign-in, adresa, plata, confirmare.
public class CheckoutPage extends BasePage {

    public By emailInput = By.cssSelector("[data-test='email']");
    public By passwordInput = By.cssSelector("[data-test='password']");
    public By loginBtn = By.cssSelector("[data-test='login-submit']");
    public By proceed2 = By.cssSelector("[data-test='proceed-2']");

    public By country = By.cssSelector("[data-test='country']");

    public By postcode = By.cssSelector("input[placeholder*='Postcode' i], [data-test='postal_code'], [data-test='postcode']");
    public By houseNumber = By.cssSelector("input[placeholder*='42'], [data-test='house_number']");
    public By street = By.cssSelector("[data-test='street']");
    public By city = By.cssSelector("[data-test='city']");
    public By state = By.cssSelector("[data-test='state']");
    public By proceed3 = By.cssSelector("[data-test='proceed-3']");

    public By paymentMethod = By.cssSelector("[data-test='payment-method']");
    public By bankName = By.cssSelector("[data-test='bank_name']");
    public By accountName = By.cssSelector("[data-test='account_name']");
    public By accountNumber = By.cssSelector("[data-test='account_number']");
    public By finishBtn = By.cssSelector("[data-test='finish']");
    public By confirmation = By.cssSelector("[data-test='payment-success-message']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnSignInStep() {
        return isDisplayed(emailInput);
    }

    public boolean isOnAddressStep() {
        return isDisplayed(country);
    }

    public boolean isOnPaymentStep() {
        return isDisplayed(paymentMethod);
    }

    public void signIn(String emailValue, String pwd) {
        if (isDisplayed(emailInput)) {
            insertText(emailInput, emailValue);
            insertText(passwordInput, pwd);
            click(loginBtn);
        }
        click(proceed2);
    }

    public void fillAddress(String streetValue, String cityValue, String stateValue,
                            String countryCode, String postCode) {
        selectCountry(countryCode);
        insertText(postcode, postCode);
        insertText(houseNumber, TestData.HOUSE_NUMBER);

        if (!driver.findElements(street).isEmpty()) insertText(street, streetValue);
        if (!driver.findElements(city).isEmpty()) insertText(city, cityValue);
        if (!driver.findElements(state).isEmpty()) insertText(state, stateValue);

        click(proceed3);
    }

    private void selectCountry(String countryCode) {
        WebElement selectEl = waitForVisible(country);
        wait.until(d -> {
            try {
                return new Select(d.findElement(country)).getOptions().size() > 1;
            } catch (Exception e) {
                return false;
            }
        });
        Select sel = new Select(selectEl);
        try {
            sel.selectByValue(countryCode);
        } catch (NoSuchElementException e) {
            try {
                sel.selectByVisibleText("Romania");
            } catch (NoSuchElementException noSuchElement) {
                Reporter.log(noSuchElement.getLocalizedMessage());
            }
        }
        String current = "";
        try {
            current = sel.getFirstSelectedOption().getAttribute("value");
        } catch (NoSuchElementException _) {
        }


        // Script de fallback in cazul in care nu gasesc selectia pentru Romania
        if (current == null || current.isEmpty()) {
            ((JavascriptExecutor) driver).executeScript(
                    "const s = arguments[0]; const target = arguments[1];" +
                            "for (const o of s.options) {" +
                            "  if (o.value === target || o.textContent.trim() === target) {" +
                            "    o.selected = true; break;" +
                            "  }" +
                            "}" +
                            "s.dispatchEvent(new Event('change', {bubbles:true}));",
                    selectEl, countryCode);
        }
    }

    public void payWithBankTransfer(String bank, String acc, String iban) {
        new Select(waitForVisible(paymentMethod)).selectByValue("bank-transfer");
        insertText(bankName, bank);
        insertText(accountName, acc);
        insertText(accountNumber, iban);
        click(finishBtn);
    }

    public boolean isOrderConfirmed() {
        return isDisplayed(confirmation);
    }

    public String getConfirmationText() {
        return getText(confirmation);
    }
}
