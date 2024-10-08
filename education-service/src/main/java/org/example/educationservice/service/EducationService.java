package org.example.educationservice.service;

import lombok.RequiredArgsConstructor;
import org.example.applicationcore.event.EducationGetEvent;
import org.example.educationservice.client.CourseServiceFeignClient;
import org.example.educationservice.client.MainEducationServiceFeignClient;
import org.example.educationservice.dto.EducationResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import org.springframework.kafka.support.KafkaHeaders;


import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
public class EducationService {

    @Autowired
    private CourseServiceFeignClient courseServiceClient;

    @Autowired
    private MainEducationServiceFeignClient mainEducationServiceClient;

    private final KafkaTemplate<String, EducationGetEvent> kafkaTemplate;
    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

    public EducationResponseDto getEducation(String uuid){
        return EducationResponseDto.builder()
                .withCourseResponseDtoList(courseServiceClient.getCourseDto(uuid))
                .withMainEducationResponseDtoList(mainEducationServiceClient.getMainEducation(uuid))
                .build();
    }

    public CompletableFuture<EducationResponseDto> sendRequest(String uuid) throws ExecutionException, InterruptedException {
        String eventKey = UUID.randomUUID().toString();
        EducationGetEvent educationGetEvent = new EducationGetEvent(eventKey, uuid);

        CompletableFuture<SendResult<String, EducationGetEvent>> mainEducationFuture = kafkaTemplate
                .send("main-education-request-topic", eventKey, educationGetEvent);
        mainEducationFuture.whenComplete((result, exception) -> {
            if (exception != null) {
                LOGGER.error("Failed to sent message: {}", exception.getMessage());
            } else {
                LOGGER.info("Sent message: {}", result.getRecordMetadata());
            }
        });

        CompletableFuture<SendResult<String, EducationGetEvent>> courseEducationFuture = kafkaTemplate
                .send("course-education-request-topic", eventKey, educationGetEvent);
        courseEducationFuture.whenComplete((result, exception) -> {
            if (exception != null) {
                LOGGER.error("Failed to sent message: {}", exception.getMessage());
            } else {
                LOGGER.info("Sent message: {}", result.getRecordMetadata());
            }
        });


//        CompletableFuture<SendResult<String, EducationGetEvent>> future = kafkaTemplate
//                .send("education-get-events-topic", eventKey, educationGetEvent);
//        future.whenComplete((result, exception) -> {
//            if (exception != null) {
//                LOGGER.error("Failed to sent message: {}", exception.getMessage());
//            } else {
//                LOGGER.info("Sent message: {}", result.getRecordMetadata());
//            }
//        });

//        SendResult<String, EducationGetEvent> result = kafkaTemplate
//                .send("education-get-events-topic", uuid, educationGetEvent).get();

//        LOGGER.info("Return: {}", result.getRecordMetadata().topic());
//        LOGGER.info("Return: {}", result.getRecordMetadata().partition());
//        LOGGER.info("Return: {}", result.getRecordMetadata().offset());
        LOGGER.info("Return: {}", eventKey);

        return CompletableFuture.allOf(mainEducationFuture, courseEducationFuture)
                .thenApply(v -> {
                    SendResult<String, EducationGetEvent> mainResponse = mainEducationFuture.join();
                    SendResult<String, EducationGetEvent> courseResponse = courseEducationFuture.join();
                    return mergeResponses(mainResponse, courseResponse);
                });
    }

    private EducationResponseDto mergeResponses(SendResult<String, EducationGetEvent> mainResponse, SendResult<String, EducationGetEvent> courseResponse) {
        return new EducationResponseDto(mainResponse.getProducerRecord().value().getMainEducationResponseDtoList(), courseResponse.getProducerRecord().value().getCourseResponseDtoList());
    }


    private final Map<String, CompletableFuture<EducationGetEvent>> futures = new ConcurrentHashMap<>();

    @KafkaListener(topics = "main-education-response-topic", groupId = "education-service")
    public void consumeMainEducationResponse(EducationGetEvent response,
                                             @Header(KafkaHeaders.RECEIVED_KEY) String eventKey) {
        // Найти соответствующий future для данного eventKey и завершить его
        CompletableFuture<EducationGetEvent> future = futures.get(eventKey);
        if (future != null) {
            future.complete(response);
        }
    }

    @KafkaListener(topics = "course-education-response-topic", groupId = "education-service")
    public void consumeCourseEducationResponse(EducationGetEvent response,
                                               @Header(KafkaHeaders.RECEIVED_KEY) String eventKey) {
        // Аналогично для курсов
        CompletableFuture<EducationGetEvent> future = futures.get(eventKey);
        if (future != null) {
            future.complete(response);
        }
    }

    public CompletableFuture<EducationGetEvent> registerFuture(String eventKey) {
        CompletableFuture<EducationGetEvent> future = new CompletableFuture<>();
        futures.put(eventKey, future);
        return future;
    }

}
