package com.example.artgallerybackend;

import com.example.artgallerybackend.model.User;
import com.example.artgallerybackend.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ArtgalleryBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArtgalleryBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedAdmin(UserService userService) {
        return args -> {
            userService.findByEmail("admin@example.com").orElseGet(() -> {
                User admin = new User();
                admin.setName("Admin User");
                admin.setEmail("admin@example.com");
                admin.setPassword("admin123");
                admin.setRole(User.Role.ADMIN);
                return userService.createUser(admin);
            });
        };
    }
}