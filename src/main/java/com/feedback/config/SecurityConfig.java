package com.feedback.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
        
        .cors(cors -> {})
            // ❌ Disable CSRF (needed for APIs)
            .csrf(csrf -> csrf.disable())

            // ❌ Disable default login form (important)
            .formLogin(form -> form.disable())

            // ❌ Disable HTTP basic auth popup
            .httpBasic(basic -> basic.disable())

            // ✅ Authorization rules
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/feedbacks/**").permitAll()
                .requestMatchers("/").permitAll() // health check
                .anyRequest().authenticated()
            );

        return http.build();
    }
}