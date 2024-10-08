package org.example.educationservice.dto;

import lombok.Builder;
import org.example.applicationcore.dto.CourseResponseDto;
import org.example.applicationcore.dto.MainEducationResponseDto;

import java.util.List;

@Builder(setterPrefix = "with")
public record EducationResponseDto(
        List<MainEducationResponseDto> mainEducationResponseDtoList,
        List<CourseResponseDto> courseResponseDtoList
){
}
