package com.shopsphere.config;

import com.shopsphere.model.User;
import com.shopsphere.model.UserRole;
import com.shopsphere.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

  /**
   * Seeds a demo ADMIN and USER for quick testing.
   * Email/password:
   * - admin@shopsphere.com / password123
   * - alice@shopsphere.com / password123
   */
  @Bean
  CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    return args -> {
      if (!userRepository.existsByEmail("admin@shopsphere.com")) {
        User admin = new User("Admin", "admin@shopsphere.com", passwordEncoder.encode("password123"), UserRole.ADMIN);
        userRepository.save(admin);
      }

      if (!userRepository.existsByEmail("alice@shopsphere.com")) {
        User user = new User("Alice", "alice@shopsphere.com", passwordEncoder.encode("password123"), UserRole.USER);
        userRepository.save(user);
      }
    };
  }
}

