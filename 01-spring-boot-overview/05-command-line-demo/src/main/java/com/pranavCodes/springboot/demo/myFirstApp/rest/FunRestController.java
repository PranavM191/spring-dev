package com.pranavCodes.springboot.demo.myFirstApp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

//    Expose "/" that return "Hello World"
    @GetMapping("/")
    public String sayHello(){

        return "Hello World";
    }

    @GetMapping("/Workout")
    public String getDailyWorkout(){
        return "Hit a hard 5k!";
    }

    @GetMapping("/fortunee")
    public String getDailyFortune(){
        return "Today is your lucky day";
    }

    @Value("${coach.name}")
    public String coachName;

    @Value("${team.name}")
    public String teamName;

    @GetMapping("/teamInfo")
    public String teamInfo()
    {
        return "coach name: " + coachName + " , team name: "  + teamName;
    }
}
