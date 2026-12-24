package teach.me.skills.project.swag.labs.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class BaseApiStep {
    private RequestSpecification requestSpecification;

    protected void initializeRequestSpec() {
        requestSpecification = new RequestSpecBuilder()
                .setAccept(ContentType.ANY)
                .addFilter(new AllureRestAssured())
                .build();
    }

    protected void setBaseURL(String baseURL) {
        requestSpecification.baseUri(baseURL);
    }

    protected void setHeader(String headerName, String headerValue) {
        requestSpecification.header(headerName, headerValue);
    }

    protected void setContentType(ContentType contentType) {
        requestSpecification.contentType(contentType);
    }

    protected void setQueryParam(String queryName, Object queryValue) {
        requestSpecification.queryParam(queryName, queryValue);
    }

    protected void setBody(Object body) {
        requestSpecification.body(body);
    }

    protected Response sendRequest(Method method, String url, int statusCode) {
        Response response = given()
                .spec(requestSpecification)
                .log().all()
                .request(method, url)
                .then()
                .log().all()
                .statusCode(statusCode)
                .extract()
                .response();
        reset();
        return response;
    }

    protected void reset() {
        initializeRequestSpec();
    }
}
