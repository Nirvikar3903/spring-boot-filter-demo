package first.first.config;

import first.first.filter.AuthFilter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    @Bean
    public FilterRegistrationBean<AuthFilter> authFilter() {

        FilterRegistrationBean<AuthFilter> registration =
                new FilterRegistrationBean<>();

        registration.setFilter(new AuthFilter());

        // Apply filter only to /api/*
        registration.addUrlPatterns("/api/*");

        return registration;
    }
}