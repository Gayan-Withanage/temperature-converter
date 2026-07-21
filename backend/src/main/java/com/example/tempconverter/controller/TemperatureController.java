package com.example.tempconverter.controller;

import com.example.tempconverter.model.TemperatureLog;
import com.example.tempconverter.service.TemperatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temperatures")
@RequiredArgsConstructor
public class TemperatureController {

    private final TemperatureService temperatureService;

    // POST /api/temperatures/convert?value=25&unit=Celsius   (requires X-API-KEY header)
    @PostMapping("/convert")
    public TemperatureLog convertTemperature(
            @RequestHeader("X-API-KEY") String apiKey,
            @RequestParam double value,
            @RequestParam String unit
    ) {
        temperatureService.validateApiKey(apiKey);
        return temperatureService.convertAndSave(value, unit);
    }

    // GET /api/temperatures/safety-check?value=102&unit=F   (open endpoint, no key required)
    @GetMapping("/safety-check")
    public String checkTemperatureSafety(
            @RequestParam double value,
            @RequestParam String unit
    ) {
        return temperatureService.getSafetyWarning(value, unit);
    }

    // GET /api/temperatures/history   (requires X-API-KEY header)
    @GetMapping("/history")
    public List<TemperatureLog> getAllLogs(
            @RequestHeader("X-API-KEY") String apiKey
    ) {
        temperatureService.validateApiKey(apiKey);
        return temperatureService.getAllLogs();
    }

    // GET /api/temperatures/history/filter?unit=celsius
    @GetMapping("/history/filter")
    public List<TemperatureLog> getFilteredLogs(
            @RequestParam String unit
    ) {
        return temperatureService.getLogsByUnit(unit);
    }
}
