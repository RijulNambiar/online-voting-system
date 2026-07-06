package com.onlinevoting.service;

import com.onlinevoting.model.Candidate;
import com.onlinevoting.model.Vote;
import com.onlinevoting.model.Voter;
import com.onlinevoting.repository.CandidateRepository;
import com.onlinevoting.repository.VoteRepository;
import com.onlinevoting.repository.VoterRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final CandidateRepository candidateRepository;
    private final VoterRepository voterRepository;

    public VoteService(VoteRepository voteRepository, CandidateRepository candidateRepository,
                        VoterRepository voterRepository) {
        this.voteRepository = voteRepository;
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

    public static class AlreadyVotedException extends RuntimeException {
        public AlreadyVotedException(String message) {
            super(message);
        }
    }

    /**
     * Casts a vote for the given candidate on behalf of the given voter.
     * Guarded by:
     *  - an application-level check on the hasVoted flag
     *  - a DB-level unique constraint on votes.voter_id as a last line of defense
     *    against race conditions (e.g. double-submitted forms).
     */
    @Transactional
    public void castVote(Long voterId, Long candidateId) {
        Voter voter = voterRepository.findById(voterId)
                .orElseThrow(() -> new IllegalArgumentException("Voter not found"));

        if (voter.isHasVoted()) {
            throw new AlreadyVotedException("You have already cast your vote.");
        }

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new IllegalArgumentException("Candidate not found"));

        try {
            voteRepository.save(new Vote(voter, candidate));
        } catch (DataIntegrityViolationException e) {
            throw new AlreadyVotedException("You have already cast your vote.");
        }

        candidate.incrementVoteCount();
        candidateRepository.save(candidate);

        voter.setHasVoted(true);
        voterRepository.save(voter);
    }
}
