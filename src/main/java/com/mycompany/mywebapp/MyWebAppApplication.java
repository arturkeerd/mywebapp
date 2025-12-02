// src/main/java/com/mycompany/mywebapp/MyWebAppApplication.java
package com.mycompany.mywebapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class MyWebAppApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(MyWebAppApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(MyWebAppApplication.class, args);
    }
}