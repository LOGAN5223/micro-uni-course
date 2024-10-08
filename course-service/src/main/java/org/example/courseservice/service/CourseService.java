package org.example.courseservice.service;

import lombok.RequiredArgsConstructor;
import org.example.applicationcore.dto.CourseResponseDto;
import org.example.courseservice.dao.CourseDAO;
import org.example.courseservice.mapper.CourseMapper;
import org.example.courseservice.repo.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    public List<CourseResponseDto> getCourse(String uuid){
        List<CourseDAO> responseDAOs = courseRepository.findAllByUuid(uuid);
        if(responseDAOs.isEmpty()){
            throw new NullPointerException();
        }
        else {
            return courseMapper.toDto(responseDAOs);
        }
    }
}
