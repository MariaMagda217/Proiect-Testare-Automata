package proiect.tests.api;

import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseApiTest;
import proiect.config.TestConfig;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.hamcrest.Matchers.lessThan;

// Teste API pentru /products.
public class ProductsApiTests extends BaseApiTest {

    @Test
    public void getProductsReturnsList() {
        Reporter.log("Request: GET " + TestConfig.PRODUCTS_ENDPOINT, true);
        given()
                .when()
                .get(TestConfig.PRODUCTS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("data.size()", greaterThan(0))
                .body("data[0].id", notNullValue())
                .body("data[0].name", notNullValue());

        Reporter.log("Validari: status 200, lista nu este goala, primul produs are id si name", true);
    }

    @Test
    public void getProductsIncludesPagination() {
        Reporter.log("Request: GET " + TestConfig.PRODUCTS_ENDPOINT, true);
        given()
                .when()
                .get(TestConfig.PRODUCTS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("current_page", greaterThanOrEqualTo(1))
                .body("per_page", greaterThanOrEqualTo(1));

        Reporter.log("Validari: campurile de paginare current_page si per_page sunt prezente", true);
    }

    @Test
    public void searchProductsByKeyword() {
        Reporter.log("Setup: query param q=Pliers", true);
        Reporter.log("Request: GET " + TestConfig.PRODUCTS_SEARCH_ENDPOINT + "?q=Pliers", true);
        given()
                .queryParam("q", "Pliers")
                .when()
                .get(TestConfig.PRODUCTS_SEARCH_ENDPOINT)
                .then()
                .statusCode(200)
                .body("data.size()", greaterThan(0))
                .body("data.name", everyItem(containsStringIgnoringCase("plier")));

        Reporter.log("Validari: toate rezultatele contin 'plier' in nume (case insensitive)", true);
    }

    @Test
    public void getNonExistingProductReturns404() {
        String fakeId = "00000000-0000-0000-0000-000000000000";
        Reporter.log("Setup: id inexistent " + fakeId, true);
        Reporter.log("Request: GET " + TestConfig.PRODUCTS_ENDPOINT + "/" + fakeId, true);
        given()
                .when()
                .get(TestConfig.PRODUCTS_ENDPOINT + "/" + fakeId)
                .then()
                .statusCode(404);

        Reporter.log("Validari: status code 404 Not Found", true);
    }

    @Test
    public void getProductsRespondsUnder3Seconds() {
        Reporter.log("Request: GET " + TestConfig.PRODUCTS_ENDPOINT + " (verificare timp de raspuns)", true);
        given()
                .when()
                .get(TestConfig.PRODUCTS_ENDPOINT)
                .then()
                .statusCode(200)
                .time(lessThan(3000L));

        Reporter.log("Validari: response time < 3000 ms", true);
    }
}
