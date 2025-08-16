package com.Timetable.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // Méthode pour configurer les règles CORS
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")  // Permet les requêtes sur toutes les URL de l'API
                .allowedOrigins("http://localhost:4200")  // Ajoute l'URL de ton frontend Angular
                .allowedMethods("GET", "POST", "PUT", "DELETE")  // Méthodes autorisées
                .allowedHeaders("*");  // Accepte tous les headers
    }
}
