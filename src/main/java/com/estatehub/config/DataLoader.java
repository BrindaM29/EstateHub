package com.estatehub.config;

import com.estatehub.model.Property;
import com.estatehub.repository.PropertyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner seed(PropertyRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Property("Modern Villa", "Bangalore", 120000L, "Villa", 4, 3200,
                        "Available", "Beautiful modern villa with garden and parking."));
                repo.save(new Property("Luxury Apartment", "Hyderabad", 80000L, "Apartment", 3, 1500,
                        "Available", "Spacious 3BHK apartment in a prime location."));
                repo.save(new Property("Independent House", "Chennai", 95000L, "House", 3, 2400,
                        "Sold", "Independent house with modern design."));
            }
        };
    }
}
