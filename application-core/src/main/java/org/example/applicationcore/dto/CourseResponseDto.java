package org.example.applicationcore.dto;

import lombok.Builder;

import java.io.Serializable;
import java.util.Date;

@Builder(setterPrefix = "with")
public record CourseResponseDto(
        Long id,
        String uuid,
        Integer sequenceNumber,
        Date periodFrom,
        Date periodTo,
        Boolean presentTime,
        String school,
        String courseName,
        String description,
        String certificateUrl
) implements Serializable {
}