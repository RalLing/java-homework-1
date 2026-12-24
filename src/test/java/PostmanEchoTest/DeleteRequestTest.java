package PostmanEchoTest;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DeleteRequestTest extends BaseTest {

    @Test
    void testDeleteRequest() {
        given()
                .contentType(ContentType.TEXT)
                .body(RAW_TEXT)
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("args", equalTo(Map.of()))
                .body("data", equalTo(RAW_TEXT))
                .body("files", equalTo(Map.of()))
                .body("form", equalTo(Map.of()))
                .body("json", nullValue())
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.content-type", containsString("text/plain"))
                .body("url", equalTo("https://postman-echo.com" + "/delete"));
    }
}
