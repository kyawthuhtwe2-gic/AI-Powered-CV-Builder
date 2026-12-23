package com.gicjp.ai_powered_cv_builder.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.*;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class CorsConfig {

    @Value("${frontend.base-url}")
    private String frontendUrl;

    // Optional comma-separated extra origins, e.g. http://localhost:5173
    @Value("${CORS_EXTRA_ORIGINS:}")
    private String extraOrigins;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        List<String> origins = new ArrayList<>();
        origins.add(frontendUrl.replaceAll("/+$", ""));
        for (String extra : extraOrigins.split(",")) {
            String o = extra.trim().replaceAll("/+$", "");
            if (!o.isEmpty()) origins.add(o);
        }
        configuration.setAllowedOrigins(origins);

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