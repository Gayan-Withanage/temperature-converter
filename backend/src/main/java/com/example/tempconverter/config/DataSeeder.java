package com.example.tempconverter.config;

import com.example.tempconverter.model.ApiKey;
import com.example.tempconverter.repository.ApiKeyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ApiKeyRepository apiKeyRepository;

    public DataSeeder(ApiKeyRepository apiKeyRepository) {
        this.apiKeyRepository = apiKeyRepository;
    }

    @Override
    public void run(String... args) {
        if (apiKeyRepository.count() == 0) {
            apiKeyRepository.save(new ApiKey(null, "SUPER-SECRET-DEV-KEY-123", "Frontend-Web-App", true));
            apiKeyRepository.save(new ApiKey(null, "EXPIRED-HACKER-KEY-999", "Suspicious-Client", false));
            System.out.println(">>> Seeded 2 API keys into the 'api_keys' collection.");
        }
    }
}
