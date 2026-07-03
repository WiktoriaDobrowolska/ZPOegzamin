package com.example.sprzetsportowy.security;

import static com.vaadin.flow.spring.security.VaadinSecurityConfigurer.vaadin;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.*;
import org.springframework.security.config.annotation.web.configurers.*;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.*;
import org.springframework.security.web.*;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain chain(HttpSecurity h) throws Exception {
        h.authorizeHttpRequests(
                a ->
                        a.requestMatchers("/h2-console/**")
                                .hasRole("ADMIN")
                                .requestMatchers(
                                        "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**")
                                .hasRole("ADMIN")
                                .requestMatchers("/api/**")
                                .authenticated());
        h.csrf(c -> c.ignoringRequestMatchers("/h2-console/**", "/api/**"));
        h.headers(x -> x.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));
        h.with(vaadin(), v -> v.loginView("/login"));
        return h.build();
    }

    @Bean
    InMemoryUserDetailsManager users() {
        return new InMemoryUserDetailsManager(
                User.withUsername("klient").password("{noop}klient123").roles("USER").build(),
                User.withUsername("obsluga")
                        .password("{noop}obsluga123")
                        .roles("OBSLUGA", "USER")
                        .build(),
                User.withUsername("admin")
                        .password("{noop}admin123")
                        .roles("ADMIN", "USER")
                        .build());
    }
}
