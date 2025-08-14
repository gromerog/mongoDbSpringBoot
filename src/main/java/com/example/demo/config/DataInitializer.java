package com.example.demo.config;

import com.example.demo.model.Rol;
import com.example.demo.model.User;
import com.example.demo.repository.RolRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(RolRepository rolRepository, UserRepository userRepository) {
        return args -> {

            // Crear roles si no existen
            Rol adminRole = rolRepository.findByNombre("ROLE_ADMIN").orElseGet(() ->
                    rolRepository.save(new Rol(null, "ROLE_ADMIN"))
            );

            Rol userRole = rolRepository.findByNombre("ROLE_USER").orElseGet(() ->
                    rolRepository.save(new Rol(null, "ROLE_USER"))
            );

            // Crear usuarios si no existen
            if (!userRepository.findByEmail("admin@demo.com").isPresent()) {
                User admin = new User();
                admin.setEmail("admin@demo.com");
                admin.setPassword(new BCryptPasswordEncoder().encode("admin123"));
                admin.setRoles(List.of(adminRole));
                userRepository.save(admin);
            }

            if (!userRepository.findByEmail("user@demo.com").isPresent()) {
                User user = new User();
                user.setEmail("user@demo.com");
                user.setPassword(new BCryptPasswordEncoder().encode("user123"));
                user.setRoles(List.of(userRole));
                userRepository.save(user);
            }

            System.out.println("✔ Datos iniciales insertados correctamente.");
        };
    }
}
