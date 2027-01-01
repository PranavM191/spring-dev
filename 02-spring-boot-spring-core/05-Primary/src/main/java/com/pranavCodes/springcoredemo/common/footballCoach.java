package com.pranavCodes.springcoredemo.common;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component
@Primary
public class footballCoach implements Coach{

    @Override
    public String getDailyWorkout(){

        return "Practice Dribbling for 30 minutes";
    }
}
