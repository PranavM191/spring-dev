package com.luv2code.springboot.cruddemo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class demoSecurityConfig {

    //Add support for JDBC
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource)
    {
        JdbcUserDetailsManager theUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        //define query to retrieve the user by username
        theUserDetailsManager
                .setUsersByUsernameQuery( "select user_id, pw, active from members where user_id=?");

        //define query to retrieve the authorities by username
        theUserDetailsManager.setAuthoritiesByUsernameQuery("select user_id, role from roles where user_id=?");

        return theUserDetailsManager;
    }

    //securing endpoints using spring security
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{

        //restricting URLs based on roles
        http.authorizeHttpRequests(configurer -> configurer.requestMatchers(HttpMethod.GET, "api/employee/").hasAnyRole("EMPLOYEE")
                .requestMatchers(HttpMethod.GET, "/api/employees").hasAnyRole("EMPLOYEE")
                .requestMatchers(HttpMethod.GET, "/api/employees/**").hasAnyRole("EMPLOYEE")
                .requestMatchers(HttpMethod.PUT, "/api/employees").hasAnyRole("MANAGER")
                .requestMatchers(HttpMethod.POST, "/api/employees").hasAnyRole("MANAGER")
                .requestMatchers(HttpMethod.PATCH, "/api/employees/**").hasAnyRole("MANAGER")
                .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasAnyRole("ADMIN"));

        //use http basic authentication
        //enables a username password dialog box in the browser
        //though showing a dialog box is default behavior too by spring security
         http.httpBasic(Customizer.withDefaults());

        //disable Cross Site Request Forgery (CSRF)
        //in general not required for stateless APIs that use PUT, POST, DELETE and/or PATCH
        http.csrf(csrf-> csrf.disable());

        return http.build();
    }

    /*
    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){

        UserDetails Pranav = User.builder()
                .username("Pranav")
                .password("{noop}test123")
                .roles("EMPLOYEE", "MANAGER","ADMIN")
                .build();

        UserDetails Ayush = User.builder()
                .username("Ayush")
                .password("{noop}test456")
                .roles("MANAGER","EMPLOYEE")
                .build();

        UserDetails Tiwari = User.builder()
                .username("Tiwari")
                .password("{noop}test789")
                .roles("EMPLOYEE")
                .build();

        return new InMemoryUserDetailsManager(Pranav, Ayush, Tiwari);
    }
*/
}
