package proiect.tests.ui;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseTest;
import proiect.data.TestData;
import proiect.pages.HomePage;
import proiect.pages.LoginPage;
import proiect.pages.RegisterPage;

/// Teste UI pentru pagina de inregistrare.
public class RegisterTests extends BaseTest {

    private RegisterPage openRegister() {
        new HomePage(driver).goToSignIn();
        new LoginPage(driver).goToRegister();
        return new RegisterPage(driver);
    }

    @Test
    public void registerPageOpens() {
        Reporter.log("Actiune: deschidere pagina Register din Sign In", true);
        RegisterPage register = openRegister();

        Reporter.log("Validari: pagina Register este incarcata", true);
        Assert.assertTrue(register.isLoaded(), "Pagina de inregistrare ar trebui sa se incarce");
    }

    @Test
    public void registerNewCustomer() {
        String email = TestData.uniqueEmail();
        Reporter.log("Setup: email unic generat = " + email, true);

        Reporter.log("Actiune: completare formular Register si submit", true);
        RegisterPage register = openRegister();
        register.fillForm(email, TestData.DEFAULT_PASSWORD);
        register.submit();

        new WebDriverWait(driver, java.time.Duration.ofSeconds(15))
                .until(d -> d.getCurrentUrl().contains("/auth/login"));

        Reporter.log("Actiune: login cu noul cont", true);
        LoginPage login = new LoginPage(driver);
        login.login(email, TestData.DEFAULT_PASSWORD);

        Reporter.log("Validari: noul client este autentificat", true);
        Assert.assertTrue(login.isLoggedIn(), "New customer should be logged in");
    }

    @Test
    public void registerWithEmptyForm() {
        Reporter.log("Setup: formular gol", true);
        Reporter.log("Actiune: submit fara completarea campurilor", true);
        RegisterPage register = openRegister();
        register.submit();

        Reporter.log("Validari: ramane pe pagina Register", true);
        Assert.assertTrue(register.isLoaded(), "Utilizatorul trebuie să ramana pe pagina de inregistrare");
    }

    @Test
    public void registerWithExistingEmail() {
        Reporter.log("Setup: email deja existent = " + TestData.CUSTOMER_EMAIL, true);
        Reporter.log("Actiune: completare formular si submit", true);
        RegisterPage register = openRegister();
        register.fillForm(TestData.CUSTOMER_EMAIL, TestData.DEFAULT_PASSWORD);
        register.submit();

        Reporter.log("Validari: ramane pe pagina Register (email duplicat respins)", true);
        Assert.assertTrue(register.isLoaded(), "Adresa de e-mail existenta ar trebui sa mențina utilizatorul pe pagina de inregistrare.");
    }

    @Test
    public void registerWithShortPassword() {
        Reporter.log("Setup: parola scurta '123'", true);
        Reporter.log("Actiune: completare formular si submit", true);
        RegisterPage register = openRegister();
        register.fillForm(TestData.uniqueEmail(), "123");
        register.submit();

        Reporter.log("Validari: ramane pe pagina Register (validare parola)", true);
        Assert.assertTrue(register.isLoaded(), "Parola scurta nu trebuie sa treaca de validare");
    }
}
