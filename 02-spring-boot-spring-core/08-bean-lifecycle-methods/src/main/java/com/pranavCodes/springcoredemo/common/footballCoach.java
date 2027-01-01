package com.pranavCodes.springcoredemo.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class footballCoach implements Coach{

    //define init method
    @PostConstruct
    public void doStartupStuff(){

        System.out.println("In doStartupStuff: " + getClass().getSimpleName());
    }

    //define destroy method
    @PreDestroy
    public void doCleanupStuff(){
        System.out.println("In doCleanupStuff: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout(){

        return "Practice Dribbling for 30 minutes";
    }
}
