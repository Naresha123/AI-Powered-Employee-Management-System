package com.jsp.EmployeeManagementSystem.service;

import com.jsp.EmployeeManagementSystem.dto.ProfileSummaryRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProfileSummaryService {

    private final AiTextGenerationService aiTextGenerationService;

    public String generate(ProfileSummaryRequest request) {
        Map<String, Object> profile = Map.of(
                "name", request.getName(),
                "jobTitle", request.getJobTitle(),
                "yearsOfExperience", request.getYearsOfExperience() == null ? 0 : request.getYearsOfExperience(),
                "skills", request.getSkills(),
                "achievements", request.getAchievements() == null ? "" : request.getAchievements()
        );
        return aiTextGenerationService.generate(
                "Write a concise, professional employee profile summary in third person, " +
                        "using only facts in the supplied profile. Do not invent experience, qualifications, " +
                        "or achievements. Return only the summary, in 2 to 4 sentences.",
                "Create a profile summary from this employee-provided information: " + profile,
                200
        );
    }
}
