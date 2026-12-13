package vn.iotstar.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.iotstar.entity.*;
import vn.iotstar.repository.*;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            roles.findByName("ROLE_USER").orElseGet(() -> roles.save(Role.builder().name("ROLE_USER").build()));
            Role admin = roles.findByName("ROLE_ADMIN").orElseGet(() -> roles.save(Role.builder().name("ROLE_ADMIN").build()));
            if (!users.existsByUsername("admin"))
                users.save(User.builder().username("admin").email("admin@example.com").fullName("Quản trị")
                        .password(encoder.encode("123456")).enabled(true).role(admin).build());
        };
    }
}
