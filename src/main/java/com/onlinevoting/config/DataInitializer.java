package com.onlinevoting.config;

import com.onlinevoting.model.Role;
import com.onlinevoting.model.Voter;
import com.onlinevoting.repository.VoterRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds a default administrator account on first startup so there is always
 * a way to log in and manage candidates. Change this password immediately
 * in any real deployment (see README.md).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final VoterRepository voterRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(VoterRepository voterRepository, PasswordEncoder passwordEncoder) {
        this.voterRepository = voterRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        String adminEmail = "admin@voting.system";
        if (!voterRepository.existsByEmail(adminEmail)) {
            Voter admin = new Voter(
                    "System Administrator",
                    "ADMIN-0001",
                    adminEmail,
                    passwordEncoder.encode("Admin@123"),
                    Role.ROLE_ADMIN
            );
            voterRepository.save(admin);
            System.out.println("==========================================================");
            System.out.println(" Default admin created -> email: " + adminEmail + " / password: Admin@123");
            System.out.println(" Please change this password after first login.");
            System.out.println("==========================================================");
        }
    }
}
