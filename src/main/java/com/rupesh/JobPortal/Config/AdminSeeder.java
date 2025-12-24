package com.rupesh.JobPortal.Config;

import com.rupesh.JobPortal.Entity.Role;
import com.rupesh.JobPortal.Entity.User;
import com.rupesh.JobPortal.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminSeeder {

    @Bean
    CommandLineRunner createAdmin(UserRepository userRepository,
                                  PasswordEncoder passwordEncoder) {

        return args -> {
            if (!userRepository.existsByEmail("admin@jobportal.com")) {

                User admin = new User();
                admin.setUsername("Super Admin");
                admin.setEmail("admin@jobportal.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("✅ Admin created");
            }
        };
    }
}
