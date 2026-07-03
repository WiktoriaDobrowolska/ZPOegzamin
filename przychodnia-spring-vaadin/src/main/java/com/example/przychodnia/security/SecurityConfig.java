package com.example.przychodnia.security;

import static com.vaadin.flow.spring.security.VaadinSecurityConfigurer.vaadin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(
                auth ->
                        auth.requestMatchers("/h2-console/**")
                                .permitAll()
                                .requestMatchers(
                                        "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**")
                                .permitAll()
                                .requestMatchers("/api/**")
                                .hasAnyRole("ADMIN", "OBSLUGA"));

        http.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**", "/api/**"));

        http.headers(
                headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));

        http.with(vaadin(), vaadin -> vaadin.loginView("/login"));
        return http.build();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails klient =
                User.withUsername("klient").password("{noop}klient123").roles("USER").build();

        UserDetails obsluga =
                User.withUsername("obsluga")
                        .password("{noop}obsluga123")
                        .roles("OBSLUGA", "USER")
                        .build();

        UserDetails admin =
                User.withUsername("admin")
                        .password("{noop}admin123")
                        .roles("ADMIN", "USER")
                        .build();

        return new InMemoryUserDetailsManager(klient, obsluga, admin);
    }
}
