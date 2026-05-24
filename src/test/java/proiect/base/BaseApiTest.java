package proiect.base;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import proiect.config.TestConfig;

/**
 *  Clasa de baza pentru testele API.
 *  Configureaza baseURI + content type, filtre care logheaza
 *  request-ul si response-ul
 */
public class BaseApiTest {

    @BeforeClass
    public void setUpApi() {
        RestAssured.baseURI = TestConfig.API_BASE_URL;
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
        Reporter.log("Setup: baseURI = " + TestConfig.API_BASE_URL, true);
    }
}
