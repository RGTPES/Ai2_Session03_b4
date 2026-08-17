package com.rikkeiacademy.hr.candidate;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(
        name = "candidates",
        indexes = @Index(name = "idx_candidates_email", columnList = "email")
)
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "phone", length = 30)
    private String phone;

    @Column(name = "email", nullable = false, length = 254)
    private String email;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "candidate_skills",
            joinColumns = @JoinColumn(name = "candidate_id")
    )
    @OrderColumn(name = "skill_order")
    @Column(name = "skill", nullable = false, length = 100)
    private List<String> skills = new ArrayList<>();

    @Column(name = "years_experience", nullable = false)
    private int yearsExperience;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Candidate() {
        // Required by JPA.
    }

    private Candidate(
            String fullName,
            String phone,
            String email,
            List<String> skills,
            int yearsExperience) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.skills = new ArrayList<>(skills);
        this.yearsExperience = yearsExperience;
    }

    public static Candidate from(CandidateExtraction extraction) {
        return new Candidate(
                extraction.fullName(),
                extraction.phone(),
                extraction.email(),
                extraction.skills(),
                extraction.yearsExperience()
        );
    }

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getSkills() {
        return Collections.unmodifiableList(skills);
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
