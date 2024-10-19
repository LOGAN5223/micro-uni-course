package org.example.educationservice.controller;

import org.example.core.dto.EducationResponseDto;
import org.example.educationservice.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/education")
public class EducationController {

    @Autowired
    private EducationService educationService;

//    @GetMapping("/{uuid}")
//    public EducationResponseDto getEducation(@PathVariable String uuid){
//        return educationService.getEducation(uuid);
//    }

    @GetMapping("/{uuid}")
    public EducationResponseDto getEducation(@PathVariable String uuid) throws ExecutionException, InterruptedException {
        // Используем CompletableFuture для асинхронной обработки
        CompletableFuture<EducationResponseDto> future = educationService.sendRequest(uuid);

        // Ожидаем завершения обоих consumer-ов и возврат данных
        return future.get();  // Метод get() будет блокирующим до тех пор, пока оба результата не будут готовы
    }
}
