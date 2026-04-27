package com.nhnacademy.securityexerise.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverters.ServerBuilder;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void configureMessageConverters(ServerBuilder builder) {
        WebMvcConfigurer.super.configureMessageConverters(builder);
    }
}
