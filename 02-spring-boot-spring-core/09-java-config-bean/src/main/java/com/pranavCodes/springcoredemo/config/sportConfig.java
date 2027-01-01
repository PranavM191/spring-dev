package com.pranavCodes.springcoredemo.config;

import com.pranavCodes.springcoredemo.common.Coach;
import com.pranavCodes.springcoredemo.common.swimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class sportConfig {

    @Bean("aquatic")
    public Coach swimCoach(){

        return new swimCoach();
    }
}
