package com.onlinevoting.controller;

import com.onlinevoting.config.VoterPrincipal;
import com.onlinevoting.model.Candidate;
import com.onlinevoting.service.CandidateService;
import com.onlinevoting.service.VoteService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class VoteController {

    private final CandidateService candidateService;
    private final VoteService voteService;

    public VoteController(CandidateService candidateService, VoteService voteService) {
        this.candidateService = candidateService;
        this.voteService = voteService;
    }

    @PreAuthorize("hasAnyRole('VOTER','ADMIN')")
    @GetMapping("/vote")
    public String showBallot(Model model, @AuthenticationPrincipal VoterPrincipal principal) {
        if (principal.getVoter().isHasVoted()) {
            model.addAttribute("alreadyVoted", true);
        }
        List<Candidate> candidates = candidateService.findAll();
        model.addAttribute("candidates", candidates);
        return "vote";
    }

    @PreAuthorize("hasAnyRole('VOTER','ADMIN')")
    @PostMapping("/vote")
    public String castVote(@RequestParam Long candidateId,
                            @AuthenticationPrincipal VoterPrincipal principal,
                            Model model) {
        try {
            voteService.castVote(principal.getId(), candidateId);
            model.addAttribute("message", "Your vote has been recorded. Thank you for participating!");
        } catch (VoteService.AlreadyVotedException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "vote-confirmation";
    }

    @PreAuthorize("hasAnyRole('VOTER','ADMIN')")
    @GetMapping("/results")
    public String results(Model model) {
        List<Candidate> ranked = candidateService.findAllRankedByVotes();
        long totalVotes = ranked.stream().mapToLong(Candidate::getVoteCount).sum();
        model.addAttribute("candidates", ranked);
        model.addAttribute("totalVotes", totalVotes);
        return "results";
    }
}
