package org.example.educationservice.service;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.example.core.dto.EducationResponseDto;
import org.example.core.event.EducationGetEvent;
import org.example.educationservice.client.CourseServiceFeignClient;
import org.example.educationservice.client.MainEducationServiceFeignClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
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

    private final Map<String, CompletableFuture<EducationResponseDto>> futures = new ConcurrentHashMap<>();

    private EducationResponseDto currentResponse;

    public EducationResponseDto getEducation(String uuid){
        return EducationResponseDto.builder()
                .withCourseResponseDtoList(courseServiceClient.getCourseDto(uuid))
                .withMainEducationResponseDtoList(mainEducationServiceClient.getMainEducation(uuid))
                .build();
    }

    public CompletableFuture<EducationResponseDto> sendRequest(String uuid) throws ExecutionException, InterruptedException {
        String eventKey = UUID.randomUUID().toString();
        EducationGetEvent educationGetEvent = new EducationGetEvent(eventKey, uuid);

        ProducerRecord<String, EducationGetEvent> recordToMainEducation = new ProducerRecord<>(
                "main-education-request-topic",
                eventKey,
                educationGetEvent
        );
        ProducerRecord<String, EducationGetEvent> recordToCourse = new ProducerRecord<>(
                "course-education-request-topic",
                eventKey,
                educationGetEvent
        );
        CompletableFuture<EducationResponseDto> future = new CompletableFuture<>();

        recordToMainEducation.headers().add("messageId", UUID.randomUUID().toString().getBytes());
        recordToCourse.headers().add("messageId", UUID.randomUUID().toString().getBytes());

        futures.put(eventKey, future);

//        kafkaTemplate.send("main-education-request-topic", eventKey, educationGetEvent);
//        kafkaTemplate.send("course-education-request-topic", eventKey, educationGetEvent);
        kafkaTemplate.send(recordToMainEducation);
        kafkaTemplate.send(recordToCourse);

        return future;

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
//        LOGGER.info("Return: {}", eventKey);
//        return new EducationResponseDto(mainEducationFuture.getProducerRecord().value().getMainEducationResponseDtoList(), courseEducationFuture.getProducerRecord().value().getCourseResponseDtoList());
    }


    @KafkaListener(topics = "main-education-response-topic", groupId = "education-service")
    public void receiveMainEducationResponse(EducationResponseDto mainResponse,
                                             @Header(KafkaHeaders.RECEIVED_KEY) String eventKey) {
        CompletableFuture<EducationResponseDto> future = futures.get(eventKey);
        if (future != null) {
            if(currentResponse == null) {
                currentResponse = future.getNow(new EducationResponseDto());
            }
            currentResponse.setMainEducationResponseDtoList(mainResponse.getMainEducationResponseDtoList());
            if (currentResponse.getCourseResponseDtoList() != null) {
                future.complete(currentResponse);
            }

        }
    }

    @KafkaListener(topics = "course-education-response-topic", groupId = "education-service")
    public void receiveCourseEducationResponse(EducationResponseDto courseResponse,
                                               @Header(KafkaHeaders.RECEIVED_KEY) String eventKey) {
        CompletableFuture<EducationResponseDto> future = futures.get(eventKey);
        if (future != null) {
            if(currentResponse == null) {
                currentResponse = future.getNow(new EducationResponseDto());
            }
            currentResponse.setCourseResponseDtoList(courseResponse.getCourseResponseDtoList());

            if (currentResponse.getMainEducationResponseDtoList() != null) {

                future.complete(currentResponse);
            }

        }
    }
}
