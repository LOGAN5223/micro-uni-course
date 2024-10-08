package org.example.maineducationservice.handler;

import org.example.applicationcore.event.EducationGetEvent;
import org.example.maineducationservice.repo.MainEducationRepo;
import org.example.maineducationservice.service.MainEducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Service;
import org.springframework.kafka.support.KafkaHeaders;

@Service
public class EducationCreatedEventsHandler {

    @Autowired
    private MainEducationService mainEducationService;

    @Autowired
    private KafkaTemplate<String, EducationGetEvent> kafkaTemplate;

    @KafkaListener(topics = "main-education-request-topic", groupId = "education-created-events")
    public void answer(EducationGetEvent educationGetEvent,
                         @Header(KafkaHeaders.RECEIVED_KEY) String eventKey){
        educationGetEvent.setMainEducationResponseDtoList(mainEducationService.getMainEducation(educationGetEvent.getUuid()));
        System.out.println(educationGetEvent.toString());
        kafkaTemplate.send("main-education-response-topic", eventKey, educationGetEvent);
    }
}
