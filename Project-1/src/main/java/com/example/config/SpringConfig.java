package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.repository.InsuranceRepositoryImpl;
import com.example.service.InsuranceServiceImpl;

@Configuration
public class SpringConfig {

    @Bean
    public InsuranceServiceImpl insuranceService() {
        return new InsuranceServiceImpl();
    }

    @Bean
    public InsuranceRepositoryImpl insuranceRepository() {
        return new InsuranceRepositoryImpl();
    }
}