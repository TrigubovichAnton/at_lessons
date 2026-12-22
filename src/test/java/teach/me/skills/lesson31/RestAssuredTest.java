package teach.me.skills.lesson31;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.aspectj.bridge.IMessage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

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
        Assert.assertEquals(response.jsonPath().getInt("total_pages"), 2, "Всего страниц в ответе должно быть");
    }

    @Test()
    public void restAssuredGet2Test() {
        int idUser = 2;
        String firstName = "Janet";
        String lastName = "Weaver";
        String label = "Get a free key";

        Response response = given()
                .baseUri("https://reqres.in")
                .queryParam("id", idUser)
                .when()
                .get("/api/users")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
        Assert.assertEquals(response.jsonPath().getInt("data.id"), idUser, "ID найденного пользователя должен быть правильным " + idUser);
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), firstName, "Имя найденного пользователя должно быть правильным " + firstName);
        Assert.assertEquals(response.jsonPath().getString("data.last_name"), lastName, "Фамилия найденного пользователя должна быть правильным " + lastName);
        Assert.assertEquals(response.jsonPath().getString("_meta.cta.label"), label, "Текст label должен быть правильным " + label);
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
                       .post("/api/users")
                       .then()
                       .log().all()
                       .statusCode(201)
                       .extract().response();

    }
    @Test()
    public void restAssuredGetBookingTest() {

        BookingResponse bookingResponse = given()
                .baseUri("https://restful-booker.herokuapp.com/")
                .when()
                .get("/booking/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(BookingResponse.class);
        System.out.println(bookingResponse.toString());
        Assert.assertEquals(bookingResponse.getFirstname(), "Mary");
        Assert.assertEquals(bookingResponse.getTotalprice(), 451);
        Assert.assertEquals(bookingResponse.getBookingdates().getCheckout(), "2026-06-07");
        BookingResponse expectedBooking = BookingResponse.builder()
                .firstname("Mary")
                .lastname("Jackson")
                .totalprice(451)
                .depositpaid(true)
                .bookingdates(BookingResponse.BookingDates.builder()
                                .checkin("2023-08-05")
                                .checkout("2026-06-07")
                                .build())
                .build();

        Assert.assertEquals(bookingResponse, expectedBooking);
    }
}