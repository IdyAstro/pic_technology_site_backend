package net.pic_technology.pic_technology_site_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // En LOCAL (Angular)

                .allowedOrigins("http://localhost:4200",      // dev local Angular
                        "https://www.sirapic.net",    // front prod https
                        "http://185.98.136.125:8088")

                .allowedMethods("OPTIONS", "GET", "POST", "PUT", "DELETE", "PATCH")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        registry
                .addResourceHandler("/uploads/**")  // URL publique
                .addResourceLocations(
                        "file:///C:/Users/Diallo/spring_boot_projects/pic_technology_site_backend/uploads/"
                ); // Chemin réel sur ton PC
    }
}
