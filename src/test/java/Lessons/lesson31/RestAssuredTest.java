package Lessons.lesson31;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;


public class RestAssuredTest {

    @Test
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
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("page"), 1);
    }

    @Test
    public void restAssuredGet2Test() {
        Response response = given()
                .baseUri("https://reqres.in")
                .when()
                .get("/api/users?id=2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
        System.out.println(response.body().asString());
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), "Janet");

    }

    @Test
    public void restAssuredPostTest() {
        String bodyString =
                """
        {
            "name": "дддд",
                "job": "еееее"
        }
                """;
        Response response = given()

                .baseUri("https://reqres.in")
                .queryParam("id", 2)
                .contentType(ContentType.JSON)
                .body(bodyString)
                .when()
                .post("/api/users?id=2")
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();
        System.out.println(response.body().asString());
        Assert.assertEquals(response.statusCode(), 201);

    }
}
