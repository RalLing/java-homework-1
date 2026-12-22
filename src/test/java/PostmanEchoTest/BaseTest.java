package PostmanEchoTest;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    protected static final String RAW_TEXT = "This is expected to be sent back as part of response body.";

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://postman-echo.com";
    }
}
