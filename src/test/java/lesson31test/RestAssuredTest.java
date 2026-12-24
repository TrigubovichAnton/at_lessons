package lesson31test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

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
        Assert.assertEquals(response.jsonPath().getInt("data.id"), idUser, "ID найденного пользователя должен быть 2");
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), "Janet", "имя не совпадает");
        Assert.assertEquals(response.jsonPath().getString("data.last_name"), "Weaver", "имя не совпадает");
        Assert.assertEquals(response.jsonPath().getString("_meta.cta.label"), "Get a free key", "имя не совпадает");
    }

    @Test()
    public void restAssuredPostTest() {
        String body = """
                {
                    "name": "morpheus",
                    "job": "leader"
                }
                """;
        Map<String, String> bodyMap = Map.of(
                "name", "дддд",
                "job", "eeeee"
        );
        UserReqres userReqres = UserReqres
                .builder()
                .name("дддд")
                .job("eeeee")
                .build();
        Response response =
                given()
                        .baseUri("https://reqres.in")
                        .queryParam("id", 2)
                        .contentType(ContentType.JSON)
                        .body(userReqres)
                        .when()
                        .post("/api/users")
                        .then()
                        .log().all()
                        .statusCode(201)
                        .extract()
                        .response();
    }

    @Test
    public void restAssuredPostTest1() {
        UserReqres userReqres = UserReqres.builder()
                .name("дддд")
                .job("eeeee")
                .build();

        Response response =
                given()
                        .baseUri("https://reqres.in")
                        .contentType(ContentType.JSON)
                        .body(userReqres)
                        .when()
                        .post("/api/users")          // POST, не GET
                        .then()
                        .log().all()
                        .statusCode(201)             // ожидаем 201
                        .extract()
                        .response();
    }

    @Test()
    public void restAssuredGetBookingTest() {
        BookingResponse bookingResponse = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .when()
                .get("/booking/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(BookingResponse.class);
        System.out.println(bookingResponse.toString());
        Assert.assertEquals(bookingResponse.getFirstname(), "Sally");
        Assert.assertEquals(bookingResponse.getTotalprice(), 138);
        Assert.assertEquals(bookingResponse.getBookingdates().getCheckout(), "2022-08-06");
        BookingResponse bookingResponse1 = BookingResponse.builder()
                .firstname("Sally")
                .lastname("Smith")
                .totalprice(138)
                .depositpaid(false)
                .bookingdates(BookingResponse.BookingDates.builder()
                        .checkin("2018-12-15")
                        .checkout("2022-08-06")
                        .build())
                .build();
        Assert.assertEquals(bookingResponse, bookingResponse1);
    }

    @Test
    public void apitest() {
        Response response = given()
                .baseUri("https://automationexercise.com")
                .contentType(ContentType.JSON)
                .when()
                .get("/api/productsList")
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .response();
        JsonPath json = new JsonPath(response.htmlPath().getString("body"));
        json.prettyPrint();
    }
}