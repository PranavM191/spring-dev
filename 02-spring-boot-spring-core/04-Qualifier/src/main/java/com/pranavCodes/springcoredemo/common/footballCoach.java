package com.pranavCodes.springcoredemo.common;

import org.springframework.stereotype.Component;

@Component
public class footballCoach implements Coach{

    @Override
    public String getDailyWorkout(){

        return "Practice Dribbling for 30 minutes";
    }
}
