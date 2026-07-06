package com.onlinevoting.service;

import com.onlinevoting.model.Role;
import com.onlinevoting.model.Voter;
import com.onlinevoting.repository.VoterRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VoterService {

    private final VoterRepository voterRepository;
    private final PasswordEncoder passwordEncoder;

    public VoterService(VoterRepository voterRepository, PasswordEncoder passwordEncoder) {
        this.voterRepository = voterRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static class RegistrationException extends RuntimeException {
        public RegistrationException(String message) {
            super(message);
        }
    }

    @Transactional
    public Voter register(String fullName, String voterIdNumber, String email, String rawPassword) {
        if (voterRepository.existsByEmail(email)) {
            throw new RegistrationException("An account with this email already exists.");
        }
        if (voterRepository.existsByVoterIdNumber(voterIdNumber)) {
            throw new RegistrationException("This Voter ID number is already registered.");
        }
        Voter voter = new Voter(fullName, voterIdNumber, email, passwordEncoder.encode(rawPassword), Role.ROLE_VOTER);
        return voterRepository.save(voter);
    }

    public Voter getById(Long id) {
        return voterRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Voter not found: " + id));
    }
}
