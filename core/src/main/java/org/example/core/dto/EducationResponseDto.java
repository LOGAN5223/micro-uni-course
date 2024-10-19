package org.example.core.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder(setterPrefix = "with")
public class EducationResponseDto {
    private List<MainEducationResponseDto> mainEducationResponseDtoList;
    private List<CourseResponseDto> courseResponseDtoList;

    public EducationResponseDto() {
    }

    public EducationResponseDto(List<MainEducationResponseDto> mainEducationResponseDtoList,
                                List<CourseResponseDto> courseResponseDtoList) {
        this.mainEducationResponseDtoList = mainEducationResponseDtoList;
        this.courseResponseDtoList = courseResponseDtoList;
    }
}