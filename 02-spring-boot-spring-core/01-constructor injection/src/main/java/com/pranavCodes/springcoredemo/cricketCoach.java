package com.pranavCodes.springcoredemo;

import org.springframework.stereotype.Component;

@Component
public class cricketCoach implements Coach{

    @Override
    public String getDailyWorkout(){

        return "Practice fast bowling without having a shoulder niggle Hazlewood!";
    }
}
