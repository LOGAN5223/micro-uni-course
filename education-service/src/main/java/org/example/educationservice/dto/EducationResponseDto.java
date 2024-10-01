package org.example.educationservice.dto;

import lombok.Builder;
import org.example.maineducationservice.dto.MainEducationResponseDto;
import org.example.courseservice.dto.CourseResponseDto;
import java.util.List;

@Builder(setterPrefix = "with")
public record EducationResponseDto(
        List<MainEducationResponseDto> mainEducationResponseDtoList,
        List<CourseResponseDto> courseResponseDtoList
){
}
