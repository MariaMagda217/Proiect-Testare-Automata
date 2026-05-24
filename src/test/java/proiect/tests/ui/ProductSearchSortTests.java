package proiect.tests.ui;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseTest;
import proiect.pages.HomePage;

import java.util.List;

/// Teste UI pentru cautarea si sortarea produselor.
public class ProductSearchSortTests extends BaseTest {

    @Test
    public void searchReturnsMatches() {
        Reporter.log("Setup: termen de cautare = 'Pliers'", true);
        Reporter.log("Actiune: cautare pe homepage", true);
        HomePage home = new HomePage(driver);
        home.search("Pliers");

        List<String> names = home.getProductNames();
        Reporter.log("Validari: cel putin un nume contine 'plier'", true);
        Assert.assertFalse(names.isEmpty(), "Cautarea ar trebui sa returneze rezultate");
        Assert.assertTrue(names.stream().anyMatch(n -> n.toLowerCase().contains("plier")));
    }

    @Test
    public void searchUnknownTerm() {
        String unknown = "xyz-no-such-product-123";
        Reporter.log("Setup: termen necunoscut = " + unknown, true);
        Reporter.log("Actiune: cautare", true);
        HomePage home = new HomePage(driver);
        home.search(unknown);

        List<WebElement> names = driver.findElements(home.productNames);
        boolean anyMatch = names.stream()
                .anyMatch(n -> n.getText().toLowerCase().contains(unknown));

        Reporter.log("Validari: niciun produs nu corespunde termenului", true);
        Assert.assertFalse(anyMatch, "Niciun produs nu trebuie sa corespunda termenului necunoscut");
    }

    @Test
    public void resetSearchRestoresList() {
        HomePage home = new HomePage(driver);
        int total = home.productCount();
        Reporter.log("Setup: numar initial de produse = " + total, true);
        Assert.assertTrue(total > 0);

        Reporter.log("Actiune: cautare 'Pliers' apoi reset", true);
        home.search("Pliers");
        home.resetSearch();

        Reporter.log("Validari: lista revine la dimensiunea initiala", true);
        Assert.assertEquals(home.productCount(), total, "Resetarea ar trebui sa restabilească lista completa");
    }

    @Test
    public void sortByPriceAscending() {
        Reporter.log("Actiune: sortare dupa pret crescator", true);
        HomePage home = new HomePage(driver);
        home.sortBy("price,asc");

        List<Double> prices = home.getProductPrices();
        Reporter.log("Validari: lista neagola si preturile cresc", true);
        Assert.assertFalse(prices.isEmpty());
        for (int i = 1; i < prices.size(); i++) {
            Assert.assertTrue(prices.get(i) >= prices.get(i - 1), "Preturile ar trebui sa fie în crestere");
        }
    }

    @Test
    public void sortByPriceDescending() {
        Reporter.log("Actiune: sortare dupa pret descrescator", true);
        HomePage home = new HomePage(driver);
        home.sortBy("price,desc");

        List<Double> prices = home.getProductPrices();
        Reporter.log("Validari: lista neagola si preturile scad", true);
        Assert.assertFalse(prices.isEmpty());
        for (int i = 1; i < prices.size(); i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i - 1), "Preturile ar trebui sa scada");
        }
    }
}
