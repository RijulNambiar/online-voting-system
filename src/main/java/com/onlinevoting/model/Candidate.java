package com.onlinevoting.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

/**
 * Represents a candidate that voters can vote for in an election.
 */
@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String party;

    @Column(length = 1000)
    private String bio;

    /** Denormalized vote count for fast tallying / result display. */
    private long voteCount = 0;

    public Candidate() {
    }

    public Candidate(String name, String party, String bio) {
        this.name = name;
        this.party = party;
        this.bio = bio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParty() {
        return party;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public long getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(long voteCount) {
        this.voteCount = voteCount;
    }

    public void incrementVoteCount() {
        this.voteCount++;
    }
}
