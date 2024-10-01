package org.example.educationservice.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.antlr.v4.runtime.misc.NotNull;
import org.example.maineducationservice.dto.MainEducationResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@FeignClient(name = "MAIN-EDUCATION-SERVICE")
public interface MainEducationServiceFeignClient {
    @GetMapping("/main-education/{uuid}")
    @Retry(name = "main-education-service", fallbackMethod = "getMainEducationInfoFallback")
    @CircuitBreaker(name = "main-education-service", fallbackMethod = "getMainEducationInfoFallback")
    List<MainEducationResponseDto> getMainEducation(@PathVariable String uuid);

    default List<MainEducationResponseDto> getMainEducationInfoFallback(String uuid, Throwable exception){
        System.out.println("======================================");
        System.out.println("Main-education-service report:");
        System.out.println("Requesting uuid: " + uuid);
        System.out.println("Exception: " + exception.getMessage());
        System.out.println("======================================");
        return List.of(new MainEducationResponseDto(
                1L,
                "example-uuid",
                0,
                new Date(1L),
                new Date(1L),
                false,
                "example-institution",
                "example-faculty",
                "example-speciality"
        ));
    }
}
