package com.example.EmployeeManagement.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public org.modelmapper.ModelMapper modelMap(){
        return new org.modelmapper.ModelMapper();
    }
}
