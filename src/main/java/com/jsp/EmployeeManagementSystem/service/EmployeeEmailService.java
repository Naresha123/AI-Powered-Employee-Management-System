package com.jsp.EmployeeManagementSystem.service;

import com.jsp.EmployeeManagementSystem.dto.EmployeeEmailRequest;
import com.jsp.EmployeeManagementSystem.dto.EmployeeEmailResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmployeeEmailService {

    private final AiTextGenerationService aiTextGenerationService;

    public EmployeeEmailResponse generate(EmployeeEmailRequest request) {
        Map<String, String> information = new LinkedHashMap<>();
        information.put("employeeName", request.getEmployeeName());
        addIfPresent(information, "jobTitle", request.getJobTitle());
        addIfPresent(information, "companyName", request.getCompanyName());
        addIfPresent(information, "details", request.getDetails());

        String instructions = "Draft a professional " + describe(request.getType()) + " email. " +
                "Use only the facts provided; do not invent dates, policies, compensation, or promises. " +
                "Return exactly two labeled sections: Subject: on the first line, then Body: followed by the email. " +
                "Keep it warm, clear, and concise. Do not include placeholders.";
        String input = "Create this email using the following information: " + information;
        String generated = aiTextGenerationService.generate(instructions, input, 350);
        return parse(generated);
    }

    private String describe(EmployeeEmailRequest.EmailType type) {
        return switch (type) {
            case WELCOME -> "welcome for a new employee";
            case PROMOTION -> "promotion announcement";
            case APPRECIATION -> "employee appreciation";
            case LEAVE_APPROVAL -> "leave approval";
        };
    }

    private void addIfPresent(Map<String, String> information, String key, String value) {
        if (value != null && !value.isBlank()) information.put(key, value.trim());
    }

    private EmployeeEmailResponse parse(String generated) {
        String[] lines = generated.split("\\R", 2);
        if (lines.length == 2 && lines[0].regionMatches(true, 0, "Subject:", 0, 8)) {
            String subject = lines[0].substring(8).trim();
            String body = lines[1].trim().replaceFirst("(?i)^Body:\\s*", "");
            return new EmployeeEmailResponse(subject, body);
        }
        return new EmployeeEmailResponse("Employee update", generated);
    }
}
