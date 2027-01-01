package com.pranavCodes.springcoredemo.rest;

import com.pranavCodes.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demoController {

    private Coach myCoach;
    private Coach anotherCoach;

    public demoController(){

        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Autowired
    private void setCoach(
            @Qualifier("footballCoach") Coach thisCoach,
            @Qualifier("footballCoach") Coach thisAnotherCoach )
    {
        this.myCoach = thisCoach;
        this.anotherCoach = thisAnotherCoach;
    }

    @GetMapping("/GetWorkout")
    public String getWorkout()
    {
        return myCoach.getDailyWorkout();
    }

    @GetMapping("/check")
    public String checkScope(){

        return ("Comparing beans myCoach == anotherCoach, " + (myCoach == anotherCoach));
    }
}
