package com.um.springbootprojstructure.config;

import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final AdminSeedProperties props;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminSeeder(AdminSeedProperties props, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.props = props;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!props.isEnabled()) return;

        userRepository.findByEmail(props.getEmail()).ifPresentOrElse(existing -> {
            // If it exists, ensure it has ADMIN
            if (existing.getRoles() == null || !existing.getRoles().contains(Role.ADMIN)) {
                existing.getRoles().add(Role.ADMIN);
                userRepository.save(existing);
            }
        }, () -> {
            User admin = new User();
            admin.setName(props.getName());
            admin.setEmail(props.getEmail());
            admin.setPasswordHash(passwordEncoder.encode(props.getPassword()));
            admin.setActive(true);
            admin.setRoles(Set.of(Role.ADMIN, Role.USER));
            userRepository.save(admin);
        });
    }
}
