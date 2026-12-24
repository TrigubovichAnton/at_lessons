package teach.me.skills.ui.tests.lesson32;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.api.pojo.CalculateResponse;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.core.IsEqual.equalTo;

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
                .body("definitions.types.schema.element.@name", hasItems("Add", "AddResponse", "Subtract", "SubtractResponse"))
                .extract().response();
        response.asString();
    }

    @Test
    public void restAssuredPostTest() throws JsonProcessingException {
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
        String response = given()
                .baseUri("https://funapi.dev/")
                .header("Content-Type", "text/xml; charset=utf-8")
                .header("X-Sandbox-ID", "web_be22f0a63c19423ab96f")
                .body(urlBody)
                .when()
                .post("api/soap/v1/calculator")
                .then()
                .log().all()
                .statusCode(200)
                .body("Envelope.Body.AddResponse.AddResult", equalTo("5"))
                .extract().asString();
        XmlMapper xmlMapper = new XmlMapper();
        CalculateResponse calculateResponse = xmlMapper.readValue(response, CalculateResponse.class);
        System.out.println(calculateResponse.getBody().getAddResponse().addResult);
//        Assert.assertTrue(response.asString().contains("<AddResult>5</AddResult>"), "Результат не совпадает");
    }
}
