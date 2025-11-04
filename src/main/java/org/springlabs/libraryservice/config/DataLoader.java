package org.springlabs.libraryservice.config;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springlabs.libraryservice.models.Role;
import org.springlabs.libraryservice.models.User;
import org.springlabs.libraryservice.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final Environment env;

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if(userRepository.findByUsername(env.getProperty("users.start.user.username")).isEmpty()) {
                User user = User.builder()
                        .username(env.getProperty("users.start.user.username"))
                        .password(passwordEncoder.encode(env.getProperty("users.start.user.password")))
                        .role(Role.ROLE_USER)
                        .email(env.getProperty("users.start.user.mail"))
                        .build();
                userRepository.save(user);
            }

            if(userRepository.findByUsername(env.getProperty("users.start.admin.username")).isEmpty()) {
                User admin = User.builder()
                        .username(env.getProperty("users.start.admin.username"))
                        .password(passwordEncoder.encode(env.getProperty("users.start.admin.password")))
                        .role(Role.ROLE_ADMIN)
                        .email(env.getProperty("users.start.admin.mail"))
                        .build();
                userRepository.save(admin);
            }

            System.out.println("Start users added");
        };
    }
}
