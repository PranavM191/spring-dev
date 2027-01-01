package com.pranavCodes.springcoredemo.common;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component
public class footballCoach implements Coach{

    public footballCoach(){

        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout(){

        return "Practice Dribbling for 30 minutes";
    }
}
