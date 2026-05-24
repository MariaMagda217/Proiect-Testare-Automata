package proiect.tests.ui;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseTest;
import proiect.data.TestData;
import proiect.pages.HomePage;
import proiect.pages.LoginPage;

/// Teste UI pentru autentificare.
public class LoginTests extends BaseTest {

    @Test
    public void loginCustomer() {
        Reporter.log("Setup: credentiale client valide", true);
        Reporter.log("Actiune: navigare la Sign In si login", true);
        new HomePage(driver).goToSignIn();
        LoginPage login = new LoginPage(driver);
        login.login(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);

        Reporter.log("Validari: clientul este autentificat", true);
        Assert.assertTrue(login.isLoggedIn(), "Clientul trebuie sa fie autentificat");
    }

    @Test
    public void loginAdmin() {
        Reporter.log("Setup: credentiale admin valide", true);
        Reporter.log("Actiune: navigare la Sign In si login ca admin", true);
        new HomePage(driver).goToSignIn();
        LoginPage login = new LoginPage(driver);
        login.login(TestData.ADMIN_EMAIL, TestData.ADMIN_PASSWORD);

        Reporter.log("Validari: admin-ul este autentificat", true);
        Assert.assertTrue(login.isLoggedIn(), "Administratorul trebuie sa fie autentificat");
    }

    @Test
    public void loginWithWrongPassword() {
        Reporter.log("Setup: email valid + parola gresita", true);
        Reporter.log("Actiune: trimitere formular login", true);
        new HomePage(driver).goToSignIn();
        LoginPage login = new LoginPage(driver);
        login.login(TestData.CUSTOMER_EMAIL, "Parola incorecta!");

        Reporter.log("Validari: mesaj de eroare afisat si textul contine 'invalid'", true);
        Assert.assertTrue(login.hasError(), "Ar trebui sa fie afisata o eroare");
        Assert.assertTrue(login.getErrorText().toLowerCase().contains("invalid"));
    }

    @Test
    public void loginWithUnknownEmail() {
        Reporter.log("Setup: email inexistent", true);
        Reporter.log("Actiune: trimitere formular login", true);
        new HomePage(driver).goToSignIn();
        LoginPage login = new LoginPage(driver);
        login.login("nobody.qa@example.com", "Welcome01!");

        Reporter.log("Validari: utilizatorul nu este autentificat si exista eroare", true);
        Assert.assertFalse(login.isLoggedIn(), "Utilizatorul nu trebuie sa fie autentificat");
        Assert.assertTrue(login.hasError());
    }

    @Test
    public void loginWithEmptyFields() {
        Reporter.log("Setup: formular gol", true);
        Reporter.log("Actiune: submit fara completarea campurilor", true);
        new HomePage(driver).goToSignIn();
        LoginPage login = new LoginPage(driver);
        login.submitEmpty();

        Reporter.log("Validari: utilizatorul nu este autentificat", true);
        Assert.assertFalse(login.isLoggedIn(), "Utilizatorul nu trebuie sa fie autentificat cu campuri goale");
    }
}
