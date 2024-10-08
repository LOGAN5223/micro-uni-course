package org.example.courseservice.controller;

import org.example.applicationcore.dto.CourseResponseDto;
import org.example.courseservice.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @Value("${config.name}")
    String name = "def";
    @Value("${spring.datasource.url}")
    String data = "a";
    @GetMapping("/status")
    public void check(){
        System.out.println(name);
        System.out.println(data);
    }

    @GetMapping("/{uuid}")
    public List<CourseResponseDto> getCourse(@PathVariable String uuid){
        return courseService.getCourse(uuid);
    }
}
