package com.training.projects.studentmanagementspringboot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Student("Rahul Sharma", "rahul@example.com", "Java", 22));
                repo.save(new Student("Priya Verma", "priya@example.com", "Angular", 21));
            }
        };
    }
}
