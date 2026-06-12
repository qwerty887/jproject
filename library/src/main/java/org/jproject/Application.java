package org.jproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}


// batch: https://dev.to/amrutprabhu/spring-boot-jpa-bulk-insert-performance-by-100-times-fn4