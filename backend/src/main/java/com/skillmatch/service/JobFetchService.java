package com.skillmatch.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.skillmatch.model.Listing;
import com.skillmatch.repository.ListingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class JobFetchService {

    @Autowired private ListingRepository listingRepository;

    public int fetchAndStoreJobs() {
        RestTemplate rt = new RestTemplate();
        String url = "https://remotive.com/api/remote-jobs?limit=15";
        String response = rt.getForObject(url, String.class);
        int count = 0;
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            JsonNode jobs = root.get("jobs");
            for (JsonNode job : jobs) {
                Listing l = new Listing();
                l.setTitle(job.get("title").asText());
                l.setCompany(job.get("company_name").asText());
                l.setLocation(job.has("candidate_required_location") ? job.get("candidate_required_location").asText() : "Remote");
                l.setWorkMode("remote");
                l.setApplyUrl(job.get("url").asText());
                l.setSource("external");
                l.setMinGpa(0.0);
                l.setVisaSponsorshipRequired(false);
                List<String> skills = new ArrayList<>();
                if (job.has("tags")) job.get("tags").forEach(t -> skills.add(t.asText()));
                l.setRequiredSkills(skills.isEmpty() ? List.of("General") : skills);
                listingRepository.save(l);
                count++;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
}
