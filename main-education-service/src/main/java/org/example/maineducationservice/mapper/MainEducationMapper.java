package org.example.maineducationservice.mapper;

import org.example.applicationcore.dto.MainEducationResponseDto;
import org.example.maineducationservice.dao.MainEducationDAO;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface MainEducationMapper {
    List<MainEducationResponseDto> toDto(List<MainEducationDAO> mainEducationDAOList);
}
