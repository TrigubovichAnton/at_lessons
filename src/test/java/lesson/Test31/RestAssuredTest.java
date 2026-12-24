package lesson.Test31;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class RestAssuredTest {

    @Test()
    public void restAssuredGetTest() {
        //https://reqres.in/api/users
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

    @Test()
    public void restAssuredGet2Test() {
        //https://reqres.in/api/users
        Response response = given()
                .baseUri("https://reqres.in")
                .queryParam("id", 2)
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
        System.out.println(response.body().asString());
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), "Janet");
        Assert.assertEquals(response.jsonPath().getString("_meta.cta.label"), "Get a free key");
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
                        .post("/api/users")
                        .then()
                        .log().all()
                        .statusCode(201)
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
                        .checkin("2023-08-05").checkout("2026-06-07").build())
                .build();
        Assert.assertEquals(bookingResponse, bookingResponse1);

    }


}
