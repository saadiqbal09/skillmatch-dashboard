package com.skillmatch.controller;

import com.skillmatch.model.*;
import com.skillmatch.repository.*;
import com.skillmatch.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {

    @Autowired private StudentRepository studentRepository;
    @Autowired private ListingRepository listingRepository;
    @Autowired private MatchingService matchingService;
    @Autowired private JobFetchService jobFetchService;

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    @GetMapping("/listings")
    public List<Listing> getListings() {
        return listingRepository.findAll();
    }

    @PostMapping("/sync-jobs")
    public Map<String, Object> syncJobs() {
        int count = jobFetchService.fetchAndStoreJobs();
        return Map.of("fetched", count);
    }

    @GetMapping("/students/{id}/matches")
    public List<Map<String, Object>> getMatches(@PathVariable Long id) {
        Student student = studentRepository.findById(id).orElseThrow();
        List<Listing> listings = listingRepository.findAll();
        List<Map<String, Object>> results = new ArrayList<>();
        for (Listing l : listings) {
            results.add(matchingService.computeMatch(student, l));
        }
        results.sort((a, b) -> Long.compare((Long) b.get("score"), (Long) a.get("score")));
        return results;
    }
}
