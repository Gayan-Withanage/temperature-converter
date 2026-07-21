package com.example.tempconverter.repository;

import com.example.tempconverter.model.TemperatureLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemperatureRepository extends MongoRepository<TemperatureLog, String> {

    // Case-insensitive match against 'inputUnit' -> used by /history/filter
    List<TemperatureLog> findByInputUnitIgnoreCase(String inputUnit);

    // Bonus (see Lab 04 self-study question): records above a threshold
    List<TemperatureLog> findByInputTemperatureGreaterThan(double threshold);
}
