package org.example.maineducationservice.service;

import lombok.RequiredArgsConstructor;
import org.example.core.dto.MainEducationResponseDto;
import org.example.maineducationservice.dao.MainEducationDAO;
import org.example.maineducationservice.mapper.MainEducationMapper;
import org.example.maineducationservice.repo.MainEducationRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MainEducationService {
    private final MainEducationRepo repository;
    private final MainEducationMapper mainEducationMapper;

    public List<MainEducationResponseDto> getMainEducation(String uuid){
        List<MainEducationDAO> mainEducationDAOS = repository.findAllByUuid(uuid);
        if(mainEducationDAOS.isEmpty()){
            throw new NullPointerException();
        }
        else {
            return mainEducationMapper.toDto(mainEducationDAOS);
        }
    }
}
