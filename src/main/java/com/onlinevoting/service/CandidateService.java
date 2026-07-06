package com.onlinevoting.service;

import com.onlinevoting.model.Candidate;
import com.onlinevoting.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public List<Candidate> findAll() {
        return candidateRepository.findAll();
    }

    public List<Candidate> findAllRankedByVotes() {
        return candidateRepository.findAllByOrderByVoteCountDesc();
    }

    public Candidate findById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found: " + id));
    }

    public Candidate save(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    public void delete(Long id) {
        candidateRepository.deleteById(id);
    }
}
