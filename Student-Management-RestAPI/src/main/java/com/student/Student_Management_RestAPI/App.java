package com.student.Student_Management_RestAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.student.Student_Management_RestAPI","controller","model"})
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
