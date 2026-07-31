package com.gicjp.ai_powered_cv_builder.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.*;

import java.util.List;

@Configuration
public class CorsConfig {

    @Value("${frontend.base-url:http://localhost:3000}")
    private String frontendBaseUrl;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        String normalizedFrontendBaseUrl =
                frontendBaseUrl.replaceAll("/$", "");

        configuration.setAllowedOrigins(
                List.of(
                        "https://aipoweredcvbuilder-fq6qu9b03-acme-086e.vercel.app",
                        normalizedFrontendBaseUrl
                )
        );

        configuration.setAllowedMethods(
                List.of("*")
        );

        configuration.setAllowedHeaders(
                List.of("*")
        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration
        );

        return source;
    }
}