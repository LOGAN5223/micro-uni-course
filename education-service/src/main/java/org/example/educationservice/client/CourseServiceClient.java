//package org.example.educationservice.client;
//
//import org.example.courseservice.dto.CourseResponseDto;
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
//public class CourseServiceClient {
//
//    @Autowired
//    private RestTemplate template;
//
//    public List<CourseResponseDto> getCourseDto(String uuid) {
//        ResponseEntity<List<CourseResponseDto>> courseResponseDtoResponseEntity = template.exchange("http://COURSE-SERVICE/course/" + uuid, HttpMethod.GET, null, new ParameterizedTypeReference<List<CourseResponseDto>>() {
//        });
//        return courseResponseDtoResponseEntity.getBody();
//    }
//}
