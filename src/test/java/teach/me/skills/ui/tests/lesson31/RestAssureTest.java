package teach.me.skills.ui.tests.lesson31;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class RestAssureTest {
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

        @Test
        public void restAssuredGet2Test() {
            int idUser = 2;
            String email = "janet.weaver@reqres.in",
            firstName = "Janet";

            Response response = given()
                    .baseUri("https://reqres.in")
                    .queryParam("id", idUser)
                    .when()
                    .get("/api/users")
                    .then()
                    .log().all()
                    .statusCode(200)
                    .extract().response();
            Assert.assertEquals(response.jsonPath().getInt("data.id"), idUser, "Всего страниц в ответе должно быть 2");
            Assert.assertEquals(response.jsonPath().get("data.email"), email, "Email не совпадает");
            Assert.assertEquals(response.jsonPath().get("data.first_name"), firstName, "Имя введено некорректно");
        }

    @Test
    public void restAssuredPostTest() {
        String bodyString = """
                {"name" : "Dima",
                "job": "JT"}
                """;
        Map<String, String> bodyMap = Map.of(
             "name", "test",
             "job", "JT"
        );

//        UserReqres userReqres = UserReqres.builder().name("Dima").job("JT").build();
        Response response = given()
                .baseUri("https://reqres.in")
                .queryParam("id", 2)
                .contentType(ContentType.JSON)
                .body(bodyMap)
                .when()
                .post("/api/users")
                .then()
                .log().all()
                .statusCode(201)
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 201);

    }


    @Test
    public void restAssuredGet3Test() {

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
//                .queryParam("id", idUser)
                .when()
                .log().all()
                .get("/booking/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
//        Assert.assertEquals(response.jsonPath().getInt("data.id"), idUser, "Всего страниц в ответе должно быть 2");
//        Assert.assertEquals(response.jsonPath().get("data.email"), email, "Email не совпадает");
//        Assert.assertEquals(response.jsonPath().get("data.first_name"), firstName, "Имя введено некорректно");
    }

    @Test
    public void bookingRespunseTest() {
        BookingResponse bookingResponse = given()
                .baseUri("https://restful-booker.herokuapp.com")
//                .queryParam("id", idUser)
                .when()
                .log().all()
                .get("/booking/2")
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(BookingResponse.class);
        Assert.assertEquals(bookingResponse.getFirstname(), "Sally", "Имя не совпадает");
        Assert.assertEquals(bookingResponse.getTotalprice(), 138, "Суммы не равны");
        Assert.assertEquals(bookingResponse.getBookingdates().getCheckout(), "2022-08-06", "Даты не совпадают");

        BookingResponse bookingResponse1 = BookingResponse.builder().build();
    }
    }

