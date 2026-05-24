package proiect.tests.api;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseApiTest;
import proiect.config.TestConfig;
import proiect.data.TestData;
import proiect.utils.TokenUtils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/**
 * 1. login -> primim access_token
 * 2. apelam un endpoint protejat cu header-ul Authorization: Bearer <token>
 **/
public class TokenUsageApiTests extends BaseApiTest {

    @Test
    public void getCurrentUserWithBearerToken() {
        Reporter.log("Setup: obtinem un access token pentru customer-ul standard", true);
        String token = TokenUtils.getAccessToken(TestData.ADMIN_EMAIL, TestData.ADMIN_PASSWORD);

        Reporter.log("Validari intermediare: token-ul nu este gol", true);
        Assert.assertNotNull(token, "Access token nu trebuie sa fie null");
        Assert.assertFalse(token.isBlank(), "Access token nu trebuie sa fie gol");

        Reporter.log("Request: GET " + TestConfig.CURRENT_USER_ENDPOINT + " cu Authorization: Bearer <token>", true);
        given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get(TestConfig.CURRENT_USER_ENDPOINT)
                .then()
                .statusCode(200)
                .body("email", equalTo(TestData.ADMIN_EMAIL))
                .body("first_name", not(emptyOrNullString()));

        Reporter.log("Validari: status 200, email-ul = customer-ul autentificat, first_name nu este null", true);
    }

    @Test
    public void protectedEndpointWithoutTokenReturns401() {
        Reporter.log("Setup: nu se trimite header de Authorization", true);
        Reporter.log("Request: GET " + TestConfig.CURRENT_USER_ENDPOINT, true);

        given()
                .when()
                .get(TestConfig.CURRENT_USER_ENDPOINT)
                .then()
                .statusCode(401);

        Reporter.log("Validari: status 401 Unauthorized", true);
    }

    @Test
    public void protectedEndpointWithInvalidTokenReturns401() {
        Reporter.log("Setup: token invalid", true);
        Reporter.log("Request: GET " + TestConfig.CURRENT_USER_ENDPOINT + " cu Bearer invalid-token", true);

        given()
                .header("Authorization", "Bearer invalid-token-123")
                .when()
                .get(TestConfig.CURRENT_USER_ENDPOINT)
                .then()
                .statusCode(401);

        Reporter.log("Validari: status 401 Unauthorized", true);
    }
}
