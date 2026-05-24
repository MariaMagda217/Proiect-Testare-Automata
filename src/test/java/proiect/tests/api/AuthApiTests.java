package proiect.tests.api;

import org.testng.Reporter;
import org.testng.annotations.Test;
import proiect.base.BaseApiTest;
import proiect.config.TestConfig;
import proiect.data.TestData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

/// Teste API pentru /users/login.
public class AuthApiTests extends BaseApiTest {

    @Test
    public void loginReturnsAccessToken() {
        Reporter.log("Setup: credentiale valide de customer", true);
        String body = "{ \"email\": \"" + TestData.ADMIN_EMAIL + "\", " +
                "\"password\": \"" + TestData.ADMIN_PASSWORD + "\" }";

        Reporter.log("Request: POST " + TestConfig.LOGIN_ENDPOINT, true);
        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(TestConfig.LOGIN_ENDPOINT)
                .then()
                .statusCode(200)
                .body("access_token", not(emptyOrNullString()));

        Reporter.log("Validari: status 200 si access_token non-null", true);
    }

    @Test
    public void loginWithWrongPasswordReturns401() {
        // Folosim un email inexistent in loc de CUSTOMER_EMAIL ca sa nu
        // declansam protectia anti-brute-force a serverului (HTTP 423 Locked)
        // pe contul real de customer dupa rularea repetata a suitei.
        Reporter.log("Setup: email inexistent + parola gresita", true);
        String body = "{ \"email\": \"" + TestData.NON_EXISTENT_EMAIL + "\", " +
                "\"password\": \"wrong-password\" }";

        Reporter.log("Request: POST " + TestConfig.LOGIN_ENDPOINT, true);
        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(TestConfig.LOGIN_ENDPOINT)
                .then()
                .statusCode(401);

        Reporter.log("Validari: status code 401 Unauthorized", true);
    }

    @Test
    public void loginWithMissingPasswordIsUnauthorized() {
        Reporter.log("Setup: body fara campul password (email inexistent)", true);
        String body = "{ \"email\": \"" + TestData.NON_EXISTENT_EMAIL + "\" }";

        Reporter.log("Request: POST " + TestConfig.LOGIN_ENDPOINT, true);
        given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(TestConfig.LOGIN_ENDPOINT)
                .then()
                .statusCode(401);

        Reporter.log("Validari: status code 401 Unauthorized", true);
    }

    @Test
    public void loginWithEmptyBodyIsUnauthorized() {
        Reporter.log("Setup: body gol {}", true);

        Reporter.log("Request: POST " + TestConfig.LOGIN_ENDPOINT, true);
        given()
                .header("Content-Type", "application/json")
                .body("{}")
                .when()
                .post(TestConfig.LOGIN_ENDPOINT)
                .then()
                .statusCode(401);

        Reporter.log("Validari: status code 401 Unauthorized", true);
    }
}
