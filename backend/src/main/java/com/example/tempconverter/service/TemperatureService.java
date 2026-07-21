package com.example.tempconverter.service;

import com.example.tempconverter.exception.UnauthorizedException;
import com.example.tempconverter.model.TemperatureLog;
import com.example.tempconverter.repository.ApiKeyRepository;
import com.example.tempconverter.repository.TemperatureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TemperatureService {

    private final TemperatureRepository temperatureRepository;
    private final ApiKeyRepository apiKeyRepository;

    // ---- Security ----
    public void validateApiKey(String requestKey) {
        if (requestKey == null || requestKey.trim().isEmpty()) {
            throw new UnauthorizedException("API Key missing from HTTP Headers!");
        }
        apiKeyRepository.findByKeyValueAndActiveTrue(requestKey.trim())
                .orElseThrow(() -> new UnauthorizedException("Invalid, inactive, or revoked API Key provided!"));
    }

    // ---- Conversion + persistence ----
    public TemperatureLog convertAndSave(double value, String unit) {
        String cleanUnit = unit.trim().toUpperCase();
        double outputTemperature;
        String outputUnit;
        String normalizedInputUnit;

        if ("CELSIUS".equals(cleanUnit) || "C".equals(cleanUnit)) {
            outputTemperature = (value * 9 / 5) + 32;
            outputUnit = "FAHRENHEIT";
            normalizedInputUnit = "CELSIUS";
        } else if ("FAHRENHEIT".equals(cleanUnit) || "F".equals(cleanUnit)) {
            outputTemperature = (value - 32) * 5 / 9;
            outputUnit = "CELSIUS";
            normalizedInputUnit = "FAHRENHEIT";
        } else {
            throw new IllegalArgumentException("Unit must be C/Celsius or F/Fahrenheit");
        }

        TemperatureLog log = new TemperatureLog(
                null,
                value,
                normalizedInputUnit,
                Math.round(outputTemperature * 100.0) / 100.0,
                outputUnit,
                LocalDateTime.now()
        );
        return temperatureRepository.save(log);
    }

    // ---- Business logic: safety warning ----
    public String getSafetyWarning(double value, String unit) {
        String cleanUnit = unit.trim().toUpperCase();
        double celsiusTemp = value;

        if ("FAHRENHEIT".equals(cleanUnit) || "F".equals(cleanUnit)) {
            celsiusTemp = (value - 32) * 5 / 9;
        }

        if (celsiusTemp >= 38.0) {
            return "Warning: " + value + "\u00B0" + cleanUnit + " is dangerously HOT! Stay hydrated.";
        } else if (celsiusTemp <= 0.0) {
            return "Warning: " + value + "\u00B0" + cleanUnit + " is freezing cold! Bundle up.";
        } else {
            return "The temperature is comfortable and safe.";
        }
    }

    // ---- Queries ----
    public List<TemperatureLog> getLogsByUnit(String unit) {
        return temperatureRepository.findByInputUnitIgnoreCase(unit.trim());
    }

    public List<TemperatureLog> getAllLogs() {
        return temperatureRepository.findAll();
    }
}
