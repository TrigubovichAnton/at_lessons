package teach.me.skills.ui.tests.lesson32;

import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import teach.me.skills.project.swag.labs.api.BaseApiStep;
import teach.me.skills.project.swag.labs.api.FunapiStep;
import teach.me.skills.project.swag.labs.api.ReqresApiStep;
import teach.me.skills.project.swag.labs.api.pojo.CalculateResponse;
import teach.me.skills.ui.tests.lesson31.UserReqres;

import java.util.Map;

import static org.apache.http.HttpStatus.SC_OK;

public class RestApiTest {

    BaseApiStep baseApiStep;
    FunapiStep funapiStep;

    @BeforeMethod
    public void init() {
        baseApiStep = new ReqresApiStep();
        funapiStep = new FunapiStep();
    }

    @Test()
    public void restAssuredGetTest() {
//        baseApiStep.initializeRequestSpec();
//        baseApiStep.setBaseURL("https://reqres.in");
//        Response response = baseApiStep.sendRequest(Method.GET, "/api/users", SC_OK);
//        Assert.assertEquals(response.jsonPath().getInt("total_pages"), 2, "Всего страниц в ответе должно быть 2");
    }

    @Test()
    public void restAssuredGet2Test() {
        int expectedId = 2;
//        baseApiStep.initializeRequestSpec();
//        baseApiStep.setBaseURL("https://reqres.in");
//        baseApiStep.setQueryParam("id", expectedId);
//        Response response = baseApiStep.sendRequest(Method.GET, "/api/users", SC_OK);
        //"first_name": "Janet",
        //"last_name": "Weaver",
        //"label": "Get a free key"
//        Assert.assertEquals(response.jsonPath().getInt("data.id"), expectedId, "ID найденного пользователя должен быть правильным");
    }

    @Test
    public void getRequestTest() {
//        baseApiStep.initializeRequestSpec();
//        baseApiStep.setBaseURL("https://funapi.dev");
//        Response response = baseApiStep.sendRequest(Method.GET, "/api/soap/v1/calculator.wsdl", SC_OK);
//        response.asString();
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
        int expectedId = 2;
//        baseApiStep.initializeRequestSpec();
//        baseApiStep.setBaseURL("https://reqres.in");
//        baseApiStep.setQueryParam("id", expectedId);
//        baseApiStep.setContentType(ContentType.JSON);
//        baseApiStep.setBody(userBody);
//        Response response = baseApiStep.sendRequest(Method.GET, "/api/users", SC_OK);
    }

    @Test
    public void calculatorPostTest() {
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
        CalculateResponse calculateResponse = funapiStep.calculate(urlBody);
        Assert.assertEquals(calculateResponse.getBody().getAddResponse().addResult, 5, "Результат не совпадает");
    }
}
