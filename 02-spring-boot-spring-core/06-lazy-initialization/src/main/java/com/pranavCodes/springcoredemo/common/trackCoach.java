package com.pranavCodes.springcoredemo.common;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;


@Component
public class trackCoach implements Coach{

    public trackCoach(){
        System.out.println("In constructor: " + getClass().getSimpleName() );
    }

    @Override
    public String getDailyWorkout(){
        return "run a hard 5k!";
    }
}
