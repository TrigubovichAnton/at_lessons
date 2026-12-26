package lesson32test;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

public class CalculatorTest {
    @Test
    public void getRequestTest() {
        Response response = given()
                .baseUri("https://funapi.dev/api/soap/v1/calculator.wsdl")
                .when()
                .get()
                .then()
                .log().all()
                .statusCode(200)
                .body("definitions.@name", equalTo("Calculator"))
                .body("definitions.@targetNamespace", equalTo("https://funapi.dev/soap/calculator"))
                .body("definitions.types.schema.element.@name", hasItems("Add", "AddResponse", "Subtract", "Multiply"))

                .extract().response();
        response.asString();
    }

    @Test
    public void test() {
        String urlBody = """
                        <?xml version="1.0" encoding="utf-8"?>
                                        <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/" xmlns:calc="https://funapi.dev/soap/calculator">
                                            <soap:Body>
                                                <calc:Add>
                                                    <calc:intA>2</calc:intA>
                                                    <calc:intB>3</calc:intB>
                                                </calc:Add>
                                            </soap:Body>
                                        </soap:Envelope>
                """;

        Response response = given()
                .baseUri("https://funapi.dev/api")
                .header("Content-Type", "text/xml; charset=utf-8")
                .header("X-Sandbox-ID", "web_f84ea0ea5c1142e88f13")
                .body(urlBody)
                .when()
                .post("/soap/v1/calculator")
                .then()
                .log().all()
                .statusCode(200)
                .body("Envelope.Body.AddResponse.AddResult",equalTo("5"))
                .extract().response();
        Assert.assertTrue(response.asString().contains("<AddResult>5</AddResult>"), "Результат не совпадает");
    }


}
