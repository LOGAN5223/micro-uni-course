package org.example.maineducationservice.controller;

import org.example.maineducationservice.dto.MainEducationResponseDto;
import org.example.maineducationservice.service.MainEducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/main-education")
public class MainEducationController {

    @Autowired
    private MainEducationService mainEducationService;
    @GetMapping("/{uuid}")
    public List<MainEducationResponseDto> getMainEducation(@PathVariable String uuid){
        return mainEducationService.getMainEducation(uuid);
    }
}
