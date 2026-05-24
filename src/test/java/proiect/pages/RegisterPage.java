package proiect.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import proiect.data.TestData;

/**
 * Pagina de inregistrare. Foloseste constantele din TestData pentru
 * adresa si telefon, astfel incat testele sa fie scurte.
 */
public class RegisterPage extends BasePage {

    public By firstName = By.cssSelector("[data-test='first-name']");
    public By lastName = By.cssSelector("[data-test='last-name']");
    public By dob = By.cssSelector("[data-test='dob']");
    public By country = By.cssSelector("[data-test='country']");
    public By postalCode = By.cssSelector("[data-test='postal_code']");
    public By houseNumber = By.cssSelector("[data-test='house_number']");
    public By street = By.cssSelector("[data-test='street']");
    public By city = By.cssSelector("[data-test='city']");
    public By state = By.cssSelector("[data-test='state']");
    public By phone = By.cssSelector("[data-test='phone']");
    public By email = By.cssSelector("[data-test='email']");
    public By password = By.cssSelector("[data-test='password']");
    public By registerBtn = By.cssSelector("[data-test='register-submit']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(firstName);
    }

    public void fillForm(String emailValue, String pwd) {
        insertText(firstName, "QA");
        insertText(lastName, "Tester");
        insertText(dob, TestData.DOB);
        // Country mai intai, ca sa declanseze auto-completarea pe baza de postalcode + house number.
        new Select(waitForVisible(country)).selectByValue(TestData.COUNTRY_CODE);
        insertText(postalCode, TestData.POSTCODE);
        insertText(houseNumber, TestData.HOUSE_NUMBER);
        insertText(street, TestData.STREET);
        insertText(city, TestData.CITY);
        insertText(state, TestData.STATE);
        insertText(phone, TestData.PHONE);
        insertText(email, emailValue);
        insertText(password, pwd);
    }

    public void submit() {
        click(registerBtn);
    }
}
