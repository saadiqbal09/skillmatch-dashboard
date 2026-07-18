package com.skillmatch.config;

import com.skillmatch.model.Listing;
import com.skillmatch.repository.ListingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(ListingRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                Listing l1 = new Listing();
                l1.setTitle("Junior Backend Engineer");
                l1.setCompany("CredX");
                l1.setLocation("Bengaluru");
                l1.setWorkMode("hybrid");
                l1.setRequiredSkills(List.of("Java", "Spring Boot", "SQL"));
                l1.setMinGpa(7.5);
                l1.setVisaSponsorshipRequired(false);
                l1.setSource("manual");
                repo.save(l1);

                Listing l2 = new Listing();
                l2.setTitle("Frontend Developer Intern");
                l2.setCompany("CredX");
                l2.setLocation("Remote");
                l2.setWorkMode("remote");
                l2.setRequiredSkills(List.of("Angular", "TypeScript", "CSS"));
                l2.setMinGpa(6.5);
                l2.setVisaSponsorshipRequired(true);
                l2.setSource("manual");
                repo.save(l2);

                Listing l3 = new Listing();
                l3.setTitle("Full Stack Developer");
                l3.setCompany("CredX Labs");
                l3.setLocation("Hyderabad");
                l3.setWorkMode("onsite");
                l3.setRequiredSkills(List.of("Python", "SQL", "REST APIs"));
                l3.setMinGpa(8.0);
                l3.setVisaSponsorshipRequired(false);
                l3.setSource("manual");
                repo.save(l3);
            }
        };
    }
}
