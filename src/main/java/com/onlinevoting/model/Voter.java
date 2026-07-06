package com.onlinevoting.model;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Represents a registered voter/user of the system.
 * Also used as the authentication principal source for Spring Security.
 */
@Entity
@Table(name = "voters", uniqueConstraints = {
        @UniqueConstraint(columnNames = "voterIdNumber"),
        @UniqueConstraint(columnNames = "email")
})
public class Voter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    private String fullName;

    @NotBlank
    @Size(max = 50)
    private String voterIdNumber; // unique national/voter ID

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password; // BCrypt-hashed

    @Enumerated(EnumType.STRING)
    private Role role = Role.ROLE_VOTER;

    private boolean enabled = true;

    /** Set to true once the voter has cast their vote to prevent double voting. */
    private boolean hasVoted = false;

    private LocalDateTime registeredAt = LocalDateTime.now();

    public Voter() {
    }

    public Voter(String fullName, String voterIdNumber, String email, String password, Role role) {
        this.fullName = fullName;
        this.voterIdNumber = voterIdNumber;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getVoterIdNumber() {
        return voterIdNumber;
    }

    public void setVoterIdNumber(String voterIdNumber) {
        this.voterIdNumber = voterIdNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isHasVoted() {
        return hasVoted;
    }

    public void setHasVoted(boolean hasVoted) {
        this.hasVoted = hasVoted;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(LocalDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }
}
