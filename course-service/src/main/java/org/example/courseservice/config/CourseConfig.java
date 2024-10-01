package org.example.courseservice.config;

import org.example.courseservice.mapper.CourseMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CourseConfig {
    @Bean
    public CourseMapper courseMapper(){
        return Mappers.getMapper(CourseMapper.class);
    }
}
