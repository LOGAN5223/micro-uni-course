package org.example.maineducationservice.persistence.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "PROCESSED_EVENTS")
public class ProcessedEventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "MESSAGE_ID", nullable = false, unique = true)
    private String messageId;

    @Column(name = "EVENT_KEY",nullable = false)
    private String eventKey;

    public ProcessedEventEntity(String messageId, String eventKey) {
        this.messageId = messageId;
        this.eventKey = eventKey;
    }

    public ProcessedEventEntity() {

    }

}
