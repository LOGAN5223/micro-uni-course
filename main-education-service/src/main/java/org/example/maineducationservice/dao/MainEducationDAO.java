package org.example.maineducationservice.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "MAIN_EDUCATION", schema = "PUBLIC")
@Data
public class MainEducationDAO {
    @Id
    @Column(name = "ID")
    Long id;
    @Column(name = "UUID")
    String uuid;
    @Column(name = "SEQUENCE_NUMBER")
    Integer sequenceNumber;
    @Column(name = "PERIOD_FROM")
    Date periodFrom;
    @Column(name = "PERIOD_TO")
    Date periodTo;
    @Column(name = "PRESENT_TIME")
    Boolean presentTime;
    @Column(name = "INSTITUTION")
    String institution;
    @Column(name = "FACULTY")
    String faculty;
    @Column(name = "SPECIALITY")
    String speciality;
}
