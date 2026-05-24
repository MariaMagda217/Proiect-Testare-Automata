package proiect.tests.ui;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseTest;
import proiect.pages.CartPage;
import proiect.pages.HomePage;
import proiect.pages.ProductPage;

/// Teste UI pentru  adaugare in cos.
public class AddToCartTests extends BaseTest {

    @Test
    public void productDetailsLoads() {
        Reporter.log("Actiune: deschidere primul produs din lista", true);
        HomePage home = new HomePage(driver);
        home.openFirstProduct();

        ProductPage product = new ProductPage(driver);
        Reporter.log("Validari: pagina produsului are nume si pret > 0", true);
        Assert.assertTrue(product.isLoaded());
        Assert.assertFalse(product.getName().isBlank());
        Assert.assertTrue(product.getPrice() > 0);
    }

    @Test
    public void addProductIncrementsBadge() {
        Reporter.log("Actiune: deschidere primul produs si adaugare in cos", true);
        new HomePage(driver).openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();

        Reporter.log("Validari: insigna cosului = 1", true);
        Assert.assertEquals(product.getCartBadge(), 1, "Insigna cosului ar trebui sa fie 1");
    }

    @Test
    public void addProductWithQuantity() {
        Reporter.log("Setup: cantitate = 3", true);
        Reporter.log("Actiune: deschidere produs, setare cantitate, adaugare in cos, navigare la cos", true);
        new HomePage(driver).openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.setQuantity(3);
        product.addToCart();
        product.goToCart();

        CartPage cart = new CartPage(driver);
        Reporter.log("Validari: pagina cos incarcata si contine cel putin un produs", true);
        Assert.assertTrue(cart.isLoaded());
        Assert.assertTrue(cart.itemCount() >= 1);
    }

    @Test
    public void cartShowsAddedProduct() {
        Reporter.log("Actiune: adauga primul produs si navigheaza la cos", true);
        new HomePage(driver).openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        product.goToCart();

        CartPage cart = new CartPage(driver);
        Reporter.log("Validari: cosul contine cel putin un produs", true);
        Assert.assertTrue(cart.itemCount() >= 1);
    }

    @Test
    public void cartTotalIsDisplayed() {
        Reporter.log("Actiune: adauga primul produs si navigheaza la cos", true);
        new HomePage(driver).openFirstProduct();
        ProductPage product = new ProductPage(driver);
        product.addToCart();
        product.goToCart();

        CartPage cart = new CartPage(driver);
        Reporter.log("Validari: totalul cosului este afisat", true);
        Assert.assertFalse(cart.getTotal().isBlank(), "Totalul ar trebui sa fie afisat");
    }
}
