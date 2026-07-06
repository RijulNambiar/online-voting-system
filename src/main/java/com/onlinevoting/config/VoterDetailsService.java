package com.onlinevoting.config;

import com.onlinevoting.model.Voter;
import com.onlinevoting.repository.VoterRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class VoterDetailsService implements UserDetailsService {

    private final VoterRepository voterRepository;

    public VoterDetailsService(VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Voter voter = voterRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("No account found for email: " + email));
        return new VoterPrincipal(voter);
    }
}
