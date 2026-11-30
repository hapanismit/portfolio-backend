package com.smithapani.portfolio.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * DTOs returned by the portfolio API. Records keep them immutable and concise.
 */
public final class Models {

    private Models() {
    }

    public record Profile(
            String name,
            String title,
            String location,
            String email,
            String phone,
            String linkedin,
            String summary) {
    }

    public record SkillGroup(String category, List<String> items) {
    }

    public record Role(String title, String period) {
    }

    public record Experience(
            String company,
            String location,
            List<Role> roles,
            List<String> highlights) {
    }

    public record Education(
            String school,
            String location,
            String degree,
            String period) {
    }

    public record Publication(String title, String venue, String url) {
    }

    public record Portfolio(
            Profile profile,
            List<SkillGroup> skills,
            List<Experience> experience,
            List<Education> education,
            List<Publication> publications) {
    }

    public record ContactMessage(
            @NotBlank @Size(max = 100) String name,
            @NotBlank @Email String email,
            @NotBlank @Size(max = 2000) String message) {
    }
}
