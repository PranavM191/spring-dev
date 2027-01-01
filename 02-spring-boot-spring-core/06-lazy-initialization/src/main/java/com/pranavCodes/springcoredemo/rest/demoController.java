package com.pranavCodes.springcoredemo.rest;

import com.pranavCodes.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demoController {

    public Coach myCoach;

    public demoController(){

        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Autowired
    private void setCoach(@Qualifier("footballCoach") Coach thisCoach)
    {
        this.myCoach = thisCoach;
    }

    @GetMapping("/GetWorkout")
    public String getWorkout()
    {
        return myCoach.getDailyWorkout();
    }
}
