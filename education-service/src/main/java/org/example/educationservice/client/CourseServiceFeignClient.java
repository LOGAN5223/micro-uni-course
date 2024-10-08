package org.example.educationservice.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.example.applicationcore.dto.CourseResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Date;
import java.util.List;

@FeignClient(name = "COURSE-SERVICE")
public interface CourseServiceFeignClient {

    @GetMapping("/course/{uuid}")
    @Retry(name = "course-service", fallbackMethod = "getCourseInfoFallback")
    @CircuitBreaker(name = "course-service", fallbackMethod = "getCourseInfoFallback")
    List<CourseResponseDto> getCourseDto(@PathVariable String uuid);

    default List<CourseResponseDto> getCourseInfoFallback(String uuid, Throwable exception){
        System.out.println("======================================");
        System.out.println("Course-service report:");
        System.out.println("Requesting uuid: " + uuid);
        System.out.println("Exception: " + exception.getMessage());
        System.out.println("======================================");
        return List.of(new CourseResponseDto(
                1L,
                "example-uuid",
                0,
                new Date(1L),
                new Date(1L),
                false,
                "example-school",
                "example-course-name",
                "example-description",
                "example-certificate-url"
        ));
    }
}
