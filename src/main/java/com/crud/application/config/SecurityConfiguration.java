package com.crud.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration                                       //This class contains configuration settings for the application.
@EnableWebSecurity                                  //This enables Spring Security for web applications.
public class SecurityConfiguration                  //This class stores all security-related configuration.
{

    @Bean                                          //Create and manage this object inside the Spring container.
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {  //SecurityFilterChain → defines the security rules //HttpSecurity → used to configure how HTTP requests are secured
                return http
                .csrf(csrf-> csrf.disable()
                .authorizeHttpRequests(auth -> auth    //This defines who can access which API
                        .requestMatchers("/getStudent/**").permitAll()     //Any request starting with /getStudent/ is allowed without authentication.
                                    .anyRequest().authenticated()))  //All other APIs require authentication.
                        .build();           //This creates the final security configuration.
    }
}