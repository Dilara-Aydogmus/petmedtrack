package org.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.example.security.JwtAuthenticationFilter;

import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {
private final JwtAuthenticationFilter jwtAuthenticationFilter;
public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter){
    this.jwtAuthenticationFilter = jwtAuthenticationFilter;
}
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http    .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.requestMatchers("/",
                        "/index.html",
                        "/style.css",
                        "/app.js",
                        "/error").permitAll()

                        .requestMatchers(HttpMethod.POST, "/api/auth/register", "/api/auth/login").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/auth/me").hasAnyRole("USER", "VET")

                        .requestMatchers(HttpMethod.POST,
                                "/api/observations/analyze",
                                "/api/pets/*/observations",
                                "/api/pets").hasAnyRole("USER", "VET")

                        .requestMatchers(HttpMethod.GET,
                                "/api/owners/search",
                                "/api/pets/search",
                                "/api/clinics",
                                "/api/clinics/**",
                                "/api/veterinarians",
                                "/api/veterinarians/**",
                                "/api/diseases",
                                "/api/diseases/**").hasRole("VET")

                        .requestMatchers(HttpMethod.GET, "/api/**").hasAnyRole("USER", "VET")

                        .requestMatchers(HttpMethod.POST, "/api/**").hasRole("VET")

                        .requestMatchers(HttpMethod.PUT, "/api/**").hasRole("VET")

                        .requestMatchers(HttpMethod.PATCH, "/api/**").hasRole("VET")

                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasRole("VET")

                        .anyRequest().authenticated())

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

}
