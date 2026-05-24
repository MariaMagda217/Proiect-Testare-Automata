package proiect.utils;

import io.restassured.response.Response;
import proiect.config.TestConfig;
import proiect.data.TestData;

import static io.restassured.RestAssured.given;

/**
 * Helper pentru obtinerea unui access token din API-ul Practice Software Testing.
 * Flow-ul respecta pattern-ul din PDF "API Testing avansat" (login -> Bearer token).
 */
public class TokenUtils {

    public static String getAccessToken(String email, String password) {
        String body = """
                {
                  "email": "%s",
                  "password": "%s"
                }
                """.formatted(email, password);

        Response response = given()
                .baseUri(TestConfig.API_BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(TestConfig.LOGIN_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();

        return response.jsonPath().getString("access_token");
    }

    public static String getCustomerToken() {
        return getAccessToken(TestData.CUSTOMER_EMAIL, TestData.CUSTOMER_PASSWORD);
    }
}
