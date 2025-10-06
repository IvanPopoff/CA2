package com.cct.project1.config;

import com.cct.project1.entity.User;
import com.cct.project1.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserDataLoader {

    @Bean
    public CommandLineRunner loadUser(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findById("CCT1234").isEmpty()) {
                repo.save(new User("CCT1234", encoder.encode("54321"), "USER"));
            }
        };
    }
}
