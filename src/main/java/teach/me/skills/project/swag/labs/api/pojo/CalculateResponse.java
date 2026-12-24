package teach.me.skills.project.swag.labs.api.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JacksonXmlRootElement(localName = "Envelope")
public class CalculateResponse {

    @JacksonXmlProperty(localName = "Body")
    public Body body;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Body {

        @JacksonXmlProperty(localName = "AddResponse")
        public AddResponse addResponse;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class AddResponse {

        @JacksonXmlProperty(localName = "AddResult")
        public int addResult;
    }
}
