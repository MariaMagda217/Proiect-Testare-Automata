package proiect.tests.api;

import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseApiTest;
import proiect.config.TestConfig;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/// Teste API pentru /categories/tree.
public class CategoriesApiTests extends BaseApiTest {

    @Test
    public void categoriesTreeReturns200() {
        Reporter.log("Request: GET " + TestConfig.CATEGORIES_TREE_ENDPOINT, true);
        given()
                .when()
                .get(TestConfig.CATEGORIES_TREE_ENDPOINT)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));

        Reporter.log("Validari: status 200, arborele de categorii nu este gol", true);
    }

    @Test
    public void categoriesHaveNonBlankNames() {
        Reporter.log("Request: GET " + TestConfig.CATEGORIES_TREE_ENDPOINT, true);
        given()
                .when()
                .get(TestConfig.CATEGORIES_TREE_ENDPOINT)
                .then()
                .statusCode(200)
                .body("name", everyItem(not(emptyOrNullString())));

        Reporter.log("Validari: toate categoriile au nume si nu sunt nule", true);
    }

    @Test
    public void firstCategoryHasSubCategories() {
        Reporter.log("Request: GET " + TestConfig.CATEGORIES_TREE_ENDPOINT, true);
        given()
                .when()
                .get(TestConfig.CATEGORIES_TREE_ENDPOINT)
                .then()
                .statusCode(200)
                .body("[0].sub_categories", notNullValue());

        Reporter.log("Validari: prima categorie expune campul sub_categories", true);
    }
}
