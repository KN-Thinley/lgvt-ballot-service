package com.lgvt.ballot_service.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
  @Autowired
  private JwtFilter jwtAuthenticatedFilter;

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/ballot/exists/{id}", "/api/ballot/voter/{voterId}/election/{electionId}/exists",
                "/api/ballot/voter/{voterId}/status")
            .permitAll()
            .requestMatchers("/api/ballot/create").hasAuthority("VOTER")
            .requestMatchers("/api/ballot/delete/{id}", "/api/ballot/get/{id}").hasAnyAuthority("VOTER", "ADMIN")
            .requestMatchers("/api/ballot/update/{id}").hasAuthority("ADMIN")
            .anyRequest().authenticated());
    http.addFilterBefore(jwtAuthenticatedFilter, AnonymousAuthenticationFilter.class);
    return http.build();
  }
}
