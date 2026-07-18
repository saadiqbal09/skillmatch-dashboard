package com.skillmatch.service;

import com.skillmatch.model.Listing;
import com.skillmatch.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MatchingService {

    public Map<String, Object> computeMatch(Student student, Listing listing) {
        List<String> studentSkills = student.getSkills() == null ? List.of() : student.getSkills();
        List<String> requiredSkills = listing.getRequiredSkills() == null ? List.of() : listing.getRequiredSkills();

        long matchedCount = requiredSkills.stream()
                .filter(rs -> studentSkills.stream().anyMatch(ss -> ss.equalsIgnoreCase(rs)))
                .count();

        double skillScore = requiredSkills.isEmpty() ? 0 : (double) matchedCount / requiredSkills.size();
        boolean gpaOk = listing.getMinGpa() == null || student.getGpa() >= listing.getMinGpa();
        boolean authOk = !Boolean.TRUE.equals(listing.getVisaSponsorshipRequired())
                || "visa_sponsorship_ok".equalsIgnoreCase(student.getWorkAuthStatus());

        double score = (skillScore * 0.6) + (gpaOk ? 0.2 : 0) + (authOk ? 0.2 : 0);

        List<String> matchedSkills = requiredSkills.stream()
                .filter(rs -> studentSkills.stream().anyMatch(ss -> ss.equalsIgnoreCase(rs)))
                .toList();

        Map<String, Object> result = new HashMap<>();
        result.put("listing", listing);
        result.put("score", Math.round(score * 100));
        result.put("breakdown", Map.of(
                "matchedSkills", matchedSkills,
                "gpaOk", gpaOk,
                "authOk", authOk
        ));
        return result;
    }
}
