package com.example.testingspring.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class TestConfigure {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        //step 1 : Stateless management (Token Based)
        http
                .sessionManagement(c->
                        c.sessionCreationPolicy(SessionCreationPolicy.STATELESS) ) // don't need to manage the token in server

                //Step 2 : Disable CSRF
                .csrf(c->c.disable())

                //Step 3 : Autorizing HTTP Requests
                .authorizeHttpRequests(c->
                        c.anyRequest().permitAll() // now all the enpoints are public
                );

        return http.build(); // to get securityFilterChain Object
    }

}
