package com.onlinevoting.repository;

import com.onlinevoting.model.Voter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoterRepository extends JpaRepository<Voter, Long> {
    Optional<Voter> findByEmail(String email);
    Optional<Voter> findByVoterIdNumber(String voterIdNumber);
    boolean existsByEmail(String email);
    boolean existsByVoterIdNumber(String voterIdNumber);
}
