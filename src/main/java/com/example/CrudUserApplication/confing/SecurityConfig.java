package com.example.CrudUserApplication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Definiamo un utente in memoria con ruolo ADMIN
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin123") // {noop} significa senza crittografia
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(admin);
    }

    // Configuriamo quali endpoint sono protetti
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // per test con Postman, altrimenti bisogna gestire token CSRF
                .authorizeRequests()
                .requestMatchers("/salaries/**").hasRole("ADMIN") // solo admin può usare salaries
                .anyRequest().permitAll() // tutti gli altri endpoint sono liberi
                .and()
                .httpBasic(); // usiamo Basic Auth per testare con Postman

        return http.build();
    }
}