package org.example.courseservice.handler;

import jakarta.transaction.Transactional;
import org.example.core.dto.EducationResponseDto;
import org.example.core.event.EducationGetEvent;
import org.example.courseservice.persistence.entity.ProcessedEventEntity;
import org.example.courseservice.repo.ProcessedEventEntityRepository;
import org.example.courseservice.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class EducationCreatedEventsHandler {

    @Autowired
    private CourseService courseService;

    @Autowired
    private KafkaTemplate<String, EducationResponseDto> kafkaTemplate;
    @Autowired
    private ProcessedEventEntityRepository processedEventEntityRepository;

    @Transactional
    @KafkaListener(topics = "course-education-request-topic", groupId = "education-created-events")
    public void answer(@Payload EducationGetEvent educationGetEvent, @Header("messageId") String messageId,
                         @Header(KafkaHeaders.RECEIVED_KEY) String eventKey){
        ProcessedEventEntity processedEventEntity = processedEventEntityRepository.findByMessageId(messageId);

        EducationResponseDto response = new EducationResponseDto();
        response.setCourseResponseDtoList(courseService.getCourse(educationGetEvent.getUuid()));
        kafkaTemplate.send("course-education-response-topic", eventKey, response);
        if(processedEventEntity != null) {
            return;
        }
        try{
            processedEventEntityRepository.save(new ProcessedEventEntity(messageId, educationGetEvent.getEventKey()));
        }catch (DataIntegrityViolationException e){
            throw new RuntimeException(e);
        }
    }
}
