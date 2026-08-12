package com.loadstream.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.lang.NonNull;

@Configuration // Marks this class as a source of bean definitions for the application context
public class WebConfig implements WebMvcConfigurer {

    /**
     * 1. THE FILE BRIDGE (Resource Handlers)
     * This tells Spring Boot where your separate frontend folder is located.
     */
    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        // "/**" means this applys to all URL requests
        registry.addResourceHandler("/**")
                // file:/// points to the absolute path on your Windows machine
                .addResourceLocations("file:///C:/Users/User/Desktop/swag-projects/LOADSTREAM/frontend/")
                // setCachePeriod(0) ensures that when you change HTML/CSS, the changes show immediately
                .setCachePeriod(0);
    }

    /**
     * 2. THE HOMEPAGE DIRECTOR (View Controllers)
     * This ensures that when someone types 'localhost:8080', they don't get a 404.
     */
    @Override
    public void addViewControllers(@NonNull ViewControllerRegistry registry) {
        // If the user visits the root URL ("/"), send them to index.html automatically
        registry.addViewController("/").setViewName("forward:/index.html");
    }

    /**
     * 3. THE CROSS-CONNECTION (CORS)
     * This is the security 'Gatekeeper' that allows your separate frontend to talk to your backend.
     */
    @Override
    public void addCorsMappings(@NonNull CorsRegistry registry) {
        // Allows every endpoint (/**) in your project to be accessible from outside
        registry.addMapping("/**")
                // allowedOrigins("*") lets any origin (like Live Server or other ports) connect
                .allowedOrigins("*")
                // These are the HTTP actions allowed (GET to view loads, POST to add loads, etc.)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // Allows all types of data headers (JSON, Auth tokens, etc.)
                .allowedHeaders("*");
    }
}