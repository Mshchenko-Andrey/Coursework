package org.skypro.coursework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CourseworkApplication {
    public static void main(String[] args) {
        String port = System.getProperty("server.port", "8080");
        System.out.println("Starting application on port: " + port);
        SpringApplication.run(CourseworkApplication.class, args);
    }
}
