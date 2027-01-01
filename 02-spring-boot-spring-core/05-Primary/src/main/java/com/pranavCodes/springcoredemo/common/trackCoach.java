package com.pranavCodes.springcoredemo.common;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;


@Component
//@Primary
public class trackCoach implements Coach{

    
    @Override
    public String getDailyWorkout(){
        return "run a hard 5k!";
    }
}
