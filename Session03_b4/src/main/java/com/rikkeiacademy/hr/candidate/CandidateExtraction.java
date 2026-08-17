package com.rikkeiacademy.hr.candidate;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
        "fullName",
        "phone",
        "email",
        "skills",
        "yearsExperience"
})
public record CandidateExtraction(
        String fullName,
        String phone,
        String email,
        List<String> skills,
        int yearsExperience
) {
}
