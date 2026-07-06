package com.onlinevoting.repository;

import com.onlinevoting.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    Optional<Vote> findByVoter_Id(Long voterId);
    long countByCandidate_Id(Long candidateId);
}
