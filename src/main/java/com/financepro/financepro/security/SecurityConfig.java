package com.financepro.financepro.security;

import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtFilter jwtFilter)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                	    .requestMatchers("/auth/**").permitAll()

                	    .requestMatchers(
                	            "/swagger-ui/**",
                	            "/v3/api-docs/**")
                	    .permitAll()

                	    // Razorpay endpoints
                	    .requestMatchers(
                	            "/payments/create-order",
                	            "/payments/verify",
                	            "/payments/webhook")
                	    .permitAll()

                	    .requestMatchers("/admin/**")
                	    .hasRole("ADMIN")

                	    .requestMatchers("/manager/**")
                	    .hasRole("MANAGER")

                	    .requestMatchers("/customer/**")
                	    .hasRole("CUSTOMER")

                	    .anyRequest()
                	    .authenticated()
                	);
//                .authorizeHttpRequests(auth -> auth
//                		
//                        .anyRequest()
//                        .permitAll()
//                );

        http.addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}