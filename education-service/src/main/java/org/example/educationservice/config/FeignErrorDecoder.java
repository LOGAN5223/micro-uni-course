package org.example.educationservice.config;

import feign.Response;
import org.slf4j.Logger;
import feign.codec.ErrorDecoder;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

public class FeignErrorDecoder implements ErrorDecoder {
    private final static Logger LOGGER = LoggerFactory.getLogger(FeignErrorDecoder.class);

    @Override
    public Exception decode(String methodKey, Response response){
        switch (response.status()){
            case 404:
                return new ResponseStatusException(HttpStatusCode.valueOf(404), "No such an Url");
            case 500:
                if(response.reason() == null){
                    return new ResponseStatusException(HttpStatusCode.valueOf(500), methodKey.substring(methodKey.indexOf("#") + 1) + " is returning null or empty");
                }
                return new ResponseStatusException(HttpStatusCode.valueOf(500), "Unexpected server error");
            case 503:
                if(methodKey.contains("getCourse")) {
                    return new ResponseStatusException(HttpStatusCode.valueOf(503), "Course service is unavailable");
                }
                else if(methodKey.contains("getMainEducation")) {
                    return new ResponseStatusException(HttpStatusCode.valueOf(503), "Main education service is unavailable");
                }
            default:
                return new Exception(response.reason());
        }
    }
}
