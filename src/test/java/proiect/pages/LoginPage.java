package proiect.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/// Pagina de autentificare.
public class LoginPage extends BasePage {

    public By emailInput = By.cssSelector("[data-test='email']");
    public By passwordInput = By.cssSelector("[data-test='password']");
    public By loginBtn = By.cssSelector("[data-test='login-submit']");
    public By loginError = By.cssSelector("[data-test='login-error']");
    public By registerLink = By.cssSelector("[data-test='register-link']");
    public By navMenu = By.cssSelector("[data-test='nav-menu']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        insertText(emailInput, email);
        insertText(passwordInput, password);
        click(loginBtn);
    }

    public void submitEmpty() {
        click(loginBtn);
    }

    public boolean isLoggedIn() {
        return isDisplayed(navMenu);
    }

    public boolean hasError() {
        return isDisplayed(loginError);
    }

    public String getErrorText() {
        return getText(loginError);
    }

    public void goToRegister() {
        click(registerLink);
    }
}
