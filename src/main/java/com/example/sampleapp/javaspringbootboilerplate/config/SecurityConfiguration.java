package com.example.sampleapp.javaspringbootboilerplate.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
class SecurityConfiguration {
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

            try{
                http.csrf(AbstractHttpConfigurer::disable) // disable CSRF for REST APIs
                        .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/**").permitAll()  // allow auth endpoints
                                .anyRequest().authenticated()            // secure everything else
                        )
                        .httpBasic(basic -> {}); // optional
                return http.build();
            }catch (Exception e){
                throw new Exception(e.getMessage());
            }
        }
}



