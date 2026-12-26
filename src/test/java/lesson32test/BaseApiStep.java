package lesson32test;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseApiStep {
    private RequestSpecification requestSpecification;

    public void initializeRequestSpec() {
        requestSpecification = new RequestSpecBuilder()
                .setAccept(ContentType.ANY)
                .addFilter(new AllureRestAssured())
                .build();
    }
    public void setBaseURL(String baseURL) {
        requestSpecification.baseUri(baseURL);
    }
    public Response sendRequest(Method method, String url) {
        return given()
                .spec(requestSpecification)
                .request(method, url)
                .then()
                .statusCode(200)
                .extract()
                .response();
    }


}
