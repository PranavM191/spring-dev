package com.pranavCodes.springcoredemo.rest;

import com.pranavCodes.util.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class demoController {

    public final Coach myCoach;

    @Autowired
    public demoController(Coach thisCoach)
    {
        this.myCoach = thisCoach;
    }

    @GetMapping("/GetWorkout")
    public String getWorkout()
    {
        return myCoach.getDailyWorkout();
    }
}
