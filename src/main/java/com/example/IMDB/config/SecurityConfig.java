package com.example.IMDB.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                // Registration public
                .requestMatchers(HttpMethod.POST, "/api/users/register")
                .permitAll()

                // sare users movie view krskte hain
                .requestMatchers(HttpMethod.GET, "/api/movies/**")
                .hasAnyRole("USER", "ADMIN")

                // Only admin can add movies
                .requestMatchers(HttpMethod.POST, "/api/movies/**")
                .hasRole("ADMIN")

                // Only admin can update movies
                .requestMatchers(HttpMethod.PUT, "/api/movies/**")
                .hasRole("ADMIN")

                // Only admin can delete movies
                .requestMatchers(HttpMethod.DELETE, "/api/movies/**")
                .hasRole("ADMIN")

                // sirf admin hi acces kr skta hai apis ko
                .requestMatchers("/api/users/**")
                .hasRole("ADMIN")

                .anyRequest().authenticated()
            )

            .httpBasic(Customizer.withDefaults())

            
            ;

        return http.build();
    }
}