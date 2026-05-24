package proiect.tests.ui;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseTest;
import proiect.data.TestData;
import proiect.pages.CartPage;
import proiect.pages.CheckoutPage;
import proiect.pages.HomePage;
import proiect.pages.ProductPage;

/// Teste UI pentru fluxul de checkout.
public class CheckoutTests extends BaseTest {

    private CheckoutPage addProductAndOpenCheckout() {
        Reporter.log("Setup: adaugare produs in cos si navigare la checkout", true);
        new HomePage(driver).openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        product.goToCart();

        CartPage cart = new CartPage(driver);
        cart.proceedToCheckout();
        return new CheckoutPage(driver);
    }

    @Test
    public void proceedOpensSignInStep() {
        CheckoutPage checkout = addProductAndOpenCheckout();
        Reporter.log("Validari: pasul Sign In este vizibil", true);
        Assert.assertTrue(checkout.isOnSignInStep(), "Pasul de conectare ar trebui sa fie vizibil");
    }

    @Test
    public void afterSignInAddressStepOpens() {
        CheckoutPage checkout = addProductAndOpenCheckout();
        Reporter.log("Actiune: autentificare in checkout cu clientul standard", true);
        checkout.signIn(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);

        Reporter.log("Validari: pasul Address este vizibil", true);
        Assert.assertTrue(checkout.isOnAddressStep(), "Pasul de adresa ar trebui sa fie vizibil dupa conectare");
    }

    @Test
    public void afterAddressPaymentStepOpens() {
        CheckoutPage checkout = addProductAndOpenCheckout();
        Reporter.log("Actiune: autentificare + completare adresa", true);
        checkout.signIn(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        checkout.fillAddress(TestData.STREET, TestData.CITY, TestData.STATE,
                TestData.COUNTRY_CODE, TestData.POSTCODE);

        Reporter.log("Validari: pasul Payment este vizibil", true);
        Assert.assertTrue(checkout.isOnPaymentStep(), "Pasul de plata ar trebui sa fie vizibil dupa adresa");
    }

    @Test
    public void endToEndCheckoutBankTransfer() {
        CheckoutPage checkout = addProductAndOpenCheckout();
        Reporter.log("Actiune: parcurgere completa Sign In -> Address -> Payment (transfer bancar)", true);
        checkout.signIn(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        checkout.fillAddress(TestData.STREET, TestData.CITY, TestData.STATE,
                TestData.COUNTRY_CODE, TestData.POSTCODE);
        checkout.payWithBankTransfer(TestData.BANK_NAME, TestData.ACCOUNT_NAME, TestData.ACCOUNT_IBAN);

        Reporter.log("Validari: comanda este confirmata", true);
        Assert.assertTrue(checkout.isOrderConfirmed(), "Comanda trebuie confirmata");
    }

    @Test
    public void orderConfirmationMessageIsShown() {
        CheckoutPage checkout = addProductAndOpenCheckout();
        Reporter.log("Actiune: parcurgere completa flow checkout", true);
        checkout.signIn(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
        checkout.fillAddress(TestData.STREET, TestData.CITY, TestData.STATE,
                TestData.COUNTRY_CODE, TestData.POSTCODE);
        checkout.payWithBankTransfer(TestData.BANK_NAME, TestData.ACCOUNT_NAME, TestData.ACCOUNT_IBAN);

        Reporter.log("Validari: comanda este confirmata si exista mesaj", true);
        Assert.assertTrue(checkout.isOrderConfirmed());
        Assert.assertFalse(checkout.getConfirmationText().isBlank());
    }
}
