package org.example.maineducationservice.dto;

import lombok.Builder;

import java.io.Serializable;
import java.util.Date;

@Builder(setterPrefix = "with")
public record MainEducationResponseDto(
        Long id,
        String uuid,
        Integer sequenceNumber,
        Date periodFrom,
        Date periodTo,
        Boolean presentTime,
        String institution,
        String faculty,
        String speciality
) implements Serializable {
}