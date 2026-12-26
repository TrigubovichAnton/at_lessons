package lesson32test;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JacksonXmlRootElement(localName = "Envelope")
public class ResultResponse {

    @JacksonXmlProperty(localName = "Body")
    public Body body;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Body {

    }
    }
