package com.example.DAO._Hibernate.security_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(
        securedEnabled = true,
        jsr250Enabled = true,
        prePostEnabled = true
)
public class SecurityConfig {


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails userRead = User.builder()
                .username("reader")
                .password(passwordEncoder().encode("reader123"))
                .roles("READ")  // Роль READ
                .build();

        UserDetails userWrite = User.builder()
                .username("writer")
                .password(passwordEncoder().encode("writer123"))
                .roles("WRITE")  // Роль WRITE
                .build();

        UserDetails userDelete = User.builder()
                .username("deleter")
                .password(passwordEncoder().encode("deleter123"))
                .roles("DELETE")  // Роль DELETE
                .build();

        UserDetails userAdmin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("READ", "WRITE", "DELETE")  
                .build();

        UserDetails userWriteDelete = User.builder()
                .username("write_delete")
                .password(passwordEncoder().encode("wd123"))
                .roles("WRITE", "DELETE")
                .build();

        return new InMemoryUserDetailsManager(userRead, userWrite, userDelete, userAdmin, userWriteDelete);
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .defaultSuccessUrl("/persons/all", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .permitAll()
                )
                .httpBasic();

        return http.build();
    }
}