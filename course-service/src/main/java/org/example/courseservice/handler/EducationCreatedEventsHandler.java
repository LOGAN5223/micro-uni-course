package org.example.courseservice.handler;

import org.example.applicationcore.event.EducationGetEvent;
import org.example.courseservice.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Service;

@Service
public class EducationCreatedEventsHandler {

    @Autowired
    private CourseService courseService;

    @Autowired
    private KafkaTemplate<String, EducationGetEvent> kafkaTemplate;

    @KafkaListener(topics = "course-education-request-topic", groupId = "education-created-events")
    public void answer(EducationGetEvent educationGetEvent,
                         @Header(KafkaHeaders.RECEIVED_KEY) String eventKey){
        educationGetEvent.setCourseResponseDtoList(courseService.getCourse(educationGetEvent.getUuid()));
        kafkaTemplate.send("course-education-response-topic", eventKey, educationGetEvent);
    }
}
