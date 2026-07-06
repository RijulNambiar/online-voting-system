package com.onlinevoting.controller;

import com.onlinevoting.model.Candidate;
import com.onlinevoting.service.CandidateService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final CandidateService candidateService;

    public AdminController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping
    public String adminHome(Model model) {
        model.addAttribute("candidates", candidateService.findAll());
        return "admin/dashboard";
    }

    @GetMapping("/candidates/new")
    public String newCandidateForm(Model model) {
        model.addAttribute("candidate", new Candidate());
        return "admin/candidate-form";
    }

    @PostMapping("/candidates")
    public String createCandidate(@RequestParam String name,
                                   @RequestParam String party,
                                   @RequestParam(required = false) String bio) {
        candidateService.save(new Candidate(name, party, bio));
        return "redirect:/admin";
    }

    @GetMapping("/candidates/{id}/edit")
    public String editCandidateForm(@PathVariable Long id, Model model) {
        model.addAttribute("candidate", candidateService.findById(id));
        return "admin/candidate-form";
    }

    @PostMapping("/candidates/{id}")
    public String updateCandidate(@PathVariable Long id,
                                   @RequestParam String name,
                                   @RequestParam String party,
                                   @RequestParam(required = false) String bio) {
        Candidate candidate = candidateService.findById(id);
        candidate.setName(name);
        candidate.setParty(party);
        candidate.setBio(bio);
        candidateService.save(candidate);
        return "redirect:/admin";
    }

    @PostMapping("/candidates/{id}/delete")
    public String deleteCandidate(@PathVariable Long id) {
        candidateService.delete(id);
        return "redirect:/admin";
    }
}
