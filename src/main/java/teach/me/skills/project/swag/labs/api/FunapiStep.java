package teach.me.skills.project.swag.labs.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import teach.me.skills.project.swag.labs.api.pojo.CalculateResponse;

import static org.apache.http.HttpStatus.SC_OK;

public class FunapiStep extends BaseApiStep {

    public FunapiStep() {
        initializeRequestSpec();
        setBaseURL("https://funapi.dev");
        setHeader("X-Sandbox-ID", "web_bc2b4f068cab4f5ebd70");
        setContentType(ContentType.XML);
    }

    public CalculateResponse calculate(String urlBody) {
        setBody(urlBody);
        String response = sendRequest(Method.POST, "api/soap/v1/calculator", SC_OK).asString();
        XmlMapper xmlMapper = new XmlMapper();
        try {
            return xmlMapper.readValue(response, CalculateResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
