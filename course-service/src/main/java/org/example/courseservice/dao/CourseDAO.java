package org.example.courseservice.dao;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name = "COURSES", schema = "PUBLIC")
@Data
public class CourseDAO {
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
    @Column(name = "SCHOOL")
    String school;
    @Column(name = "COURSE_NAME")
    String courseName;
    @Column(name = "DESCRIPTION")
    String description;
    @Column(name = "CERTIFICATE_URL")
    String certificateUrl;
}
