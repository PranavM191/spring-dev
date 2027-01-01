package com.pranavCodes.springcoredemo.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class footballCoach implements Coach{

    @Override
    public String getDailyWorkout(){

        return "Practice Dribbling for 30 minutes";
    }
}
