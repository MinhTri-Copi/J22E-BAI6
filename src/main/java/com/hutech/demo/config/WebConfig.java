package com.hutech.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(@NonNull ResourceHandlerRegistry registry) {
        // Expose the images directory from the source code to be accessible via /images/**
        // This is for development convenience so uploaded files are visible immediately
        Path uploadDir = Paths.get("src/main/resources/static/images");
        String uploadPath = uploadDir.toUri().toString();

        registry.addResourceHandler("/images/**")
                .addResourceLocations(uploadPath + "/");
    }
}
