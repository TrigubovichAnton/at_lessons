package lesson32test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ReastApiTest {
    @Test()
    public void restAssuredGetTest() {
        Response response = given()
                .baseUri("https://reqres.in")
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .body("page", equalTo(1))
                .extract().response();
        System.out.println(response.body().asString());
        Assert.assertEquals(response.jsonPath().getInt("total_pages"), 2, "Всего страниц в ответе должно быть 2");
    }
}
