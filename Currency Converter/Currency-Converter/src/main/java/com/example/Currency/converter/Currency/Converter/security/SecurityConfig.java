package com.example.Currency.converter.Currency.Converter.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // CSRF disable
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // सभी requests allow
                )
                .httpBasic(httpBasic -> httpBasic.disable()) // default login disable
                .formLogin(form -> form.disable()); // form login disable

        return http.build();
    }
}

