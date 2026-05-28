package com.proyecto.proyecto.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuración CORS centralizada para toda la aplicación
 * Reemplaza los @CrossOrigin individuales en cada controlador
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                // Permitir el frontend en desarrollo y producción
                .allowedOrigins(
                    "http://localhost:5173",      // Vite development
                    "http://localhost:3000",      // React development alternative
                    "http://127.0.0.1:5173",      // Local Vite
                    "http://127.0.0.1:3000"       // Local React alternative
                )
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);  // Cache preflight requests por 1 hora
    }
}
