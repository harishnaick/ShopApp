package com.shopsphere.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

  /**
   * Allows the React dev server (http://localhost:3000) to call the backend (http://localhost:8081).
   * Credentials are required so the browser can send the session cookie (JSESSIONID).
   */
  @Override
  public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/**")
        // Be flexible for local development (CRA, Vite, etc.)
        // Note: when allowCredentials(true) is used, you cannot use allowedOrigins("*").
        .allowedOriginPatterns("http://localhost:*", "http://127.0.0.1:*")
        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
        .allowedHeaders("*")
        .allowCredentials(true)
        .maxAge(3600);
  }
}

