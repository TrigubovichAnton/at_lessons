package teach.me.skills.ui.tests.lesson31;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class RestAssuredTest {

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

    @Test()
    public void restAssuredGet2Test() {
        int idUser = 2;
        Response response = given()
                .baseUri("https://reqres.in")
                .queryParam("id", idUser)
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
        //"first_name": "Janet",
        //"last_name": "Weaver",
        //"label": "Get a free key"
        Assert.assertEquals(response.jsonPath().getInt("data.id"), idUser, "ID найденного пользователя должен быть правильным");
    }

    @Test()
    public void restAssuredPostTest() {
        String bodyString = """
                {
                    "name": "дддд",
                    "job": "еееее"
                }
                """;
        Map<String, String> bodyMap = Map.of(
                "name", "дддд",
                "job", "еееее"
        );
        UserReqres userBody = UserReqres
                .builder()
                .name("дддд")
                .job("еееее")
                .build();

        Response response =
                given()
                        .baseUri("https://reqres.in")
                        .queryParam("id", 2)
                        .contentType(ContentType.JSON)
                        .body(userBody)
                        .when()
                        .log().all()
                        .get("/api/users")
                        .then()
                        .log().all()
                        .statusCode(200)
                        .extract()
                        .response();
    }

    @Test()
    public void restAssuredGetBookingTest() {
        BookingResponse bookingResponseActual = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .when()
                .get("/booking/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(BookingResponse.class);
        System.out.println(bookingResponseActual.toString());
        BookingResponse bookingResponseExpected;
        //firstname
        //totalprice
        //checkout
    }
}
