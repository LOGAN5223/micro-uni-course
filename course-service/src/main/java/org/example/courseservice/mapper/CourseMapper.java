package org.example.courseservice.mapper;

import org.example.courseservice.dao.CourseDAO;
import org.example.courseservice.dto.CourseResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface CourseMapper {
    List<CourseResponseDto> toDto(List<CourseDAO> courseDAOList);
}
