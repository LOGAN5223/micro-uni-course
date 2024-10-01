package org.example.maineducationservice.config;

import org.example.maineducationservice.mapper.MainEducationMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class MainEducationConfig {
    @Bean
    public MainEducationMapper mainEducationMapper(){
        return Mappers.getMapper(MainEducationMapper.class);
    }
}
