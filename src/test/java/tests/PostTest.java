package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import utils.DataFactory;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostTest extends BaseTest {

    @Test
    public void shouldCreatePostSuccessfully() {

        String requestBody = DataFactory.createPostPayload();

        given()
                .header("Content-type", "application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("Post de teste"));
    }
}
