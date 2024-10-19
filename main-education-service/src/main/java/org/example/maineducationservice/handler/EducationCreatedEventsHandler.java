package org.example.maineducationservice.handler;

import jakarta.transaction.Transactional;
import org.example.core.dto.EducationResponseDto;
import org.example.core.event.EducationGetEvent;
import org.example.maineducationservice.persistence.entity.ProcessedEventEntity;
import org.example.maineducationservice.repo.ProcessedEventEntityRepository;
import org.example.maineducationservice.service.MainEducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import org.springframework.kafka.support.KafkaHeaders;

@Service
public class EducationCreatedEventsHandler {

    @Autowired
    private MainEducationService mainEducationService;

    @Autowired
    private KafkaTemplate<String, EducationResponseDto> kafkaTemplate;
    @Autowired
    private ProcessedEventEntityRepository processedEventEntityRepository;

    @Transactional
    @KafkaListener(topics = "main-education-request-topic", groupId = "education-created-events")
    public void answer(@Payload EducationGetEvent educationGetEvent, @Header("messageId") String messageId,
                         @Header(KafkaHeaders.RECEIVED_KEY) String eventKey) {
        ProcessedEventEntity processedEventEntity = processedEventEntityRepository.findByMessageId(messageId);

        EducationResponseDto response = new EducationResponseDto();
        response.setMainEducationResponseDtoList(mainEducationService.getMainEducation(educationGetEvent.getUuid()));
        kafkaTemplate.send("main-education-response-topic", eventKey, response);
        if (processedEventEntity != null) {
            return;
        }
        try{
            processedEventEntityRepository.save(new ProcessedEventEntity(messageId, educationGetEvent.getEventKey()));
        }catch (DataIntegrityViolationException e){
            throw new RuntimeException(e);
        }
    }
}
