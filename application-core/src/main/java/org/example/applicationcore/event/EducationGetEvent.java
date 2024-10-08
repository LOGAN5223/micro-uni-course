package org.example.applicationcore.event;

import lombok.Getter;
import lombok.Setter;
import org.example.applicationcore.dto.CourseResponseDto;
import org.example.applicationcore.dto.MainEducationResponseDto;

import java.util.List;

public class EducationGetEvent {
    private String eventKey;
    private String uuid;
    private List<MainEducationResponseDto> mainEducationResponseDtoList;
    private List<CourseResponseDto> courseResponseDtoList;

    public EducationGetEvent() {
    }

    public EducationGetEvent(String eventKey, String uuid) {
        this.eventKey = eventKey;
        this.uuid = uuid;
    }

    // Геттеры и сеттеры
    public String getEventKey() {
        return eventKey;
    }

    public void setEventKey(String eventKey) {
        this.eventKey = eventKey;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public List<MainEducationResponseDto> getMainEducationResponseDtoList() {
        return mainEducationResponseDtoList;
    }

    public void setMainEducationResponseDtoList(List<MainEducationResponseDto> mainEducationResponseDtoList) {
        this.mainEducationResponseDtoList = mainEducationResponseDtoList;
    }

    public List<CourseResponseDto> getCourseResponseDtoList() {
        return courseResponseDtoList;
    }

    public void setCourseResponseDtoList(List<CourseResponseDto> courseResponseDtoList) {
        this.courseResponseDtoList = courseResponseDtoList;
    }
}
