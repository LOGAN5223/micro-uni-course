package org.example.educationservice.service;

import org.example.educationservice.client.CourseServiceFeignClient;
import org.example.educationservice.client.MainEducationServiceFeignClient;
import org.example.educationservice.dto.EducationResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EducationService {

    @Autowired
    private CourseServiceFeignClient courseServiceClient;

    @Autowired
    private MainEducationServiceFeignClient mainEducationServiceClient;

    public EducationResponseDto getEducation(String uuid){
        return EducationResponseDto.builder()
                .withCourseResponseDtoList(courseServiceClient.getCourseDto(uuid))
                .withMainEducationResponseDtoList(mainEducationServiceClient.getMainEducation(uuid))
                .build();
    }
}
