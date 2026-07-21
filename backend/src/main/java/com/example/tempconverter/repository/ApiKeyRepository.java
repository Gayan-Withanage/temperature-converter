package com.example.tempconverter.repository;

import com.example.tempconverter.model.ApiKey;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ApiKeyRepository extends MongoRepository<ApiKey, String> {
    // Finds the key and verifies it is active in a single query
    Optional<ApiKey> findByKeyValueAndActiveTrue(String keyValue);
}
