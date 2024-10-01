//package org.example.educationservice.client;
//
//import org.example.maineducationservice.dto.MainEducationResponseDto;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.ParameterizedTypeReference;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.List;
//
//@Component
//public class MainEducationServiceClient {
//    @Autowired
//    private RestTemplate template;
//
//    public List<MainEducationResponseDto> getMainEducation(String uuid){
//        ResponseEntity<List<MainEducationResponseDto>> mainEducationResponseDtoResponseEntity = template.exchange("http://MAIN-EDUCATION-SERVICE/main-education/" + uuid, HttpMethod.GET, null, new ParameterizedTypeReference<List<MainEducationResponseDto>>() {
//        });
//        return mainEducationResponseDtoResponseEntity.getBody();
//    }
//}
