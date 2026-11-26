package com.school.backend.controller;

import com.school.backend.entity.SchoolSettings;
import com.school.backend.service.SchoolSettingsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = "*")
public class SchoolSettingsController {

    private final SchoolSettingsService settingsService;

    public SchoolSettingsController(SchoolSettingsService settingsService) {
        this.settingsService = settingsService;
    }

    @GetMapping
    public SchoolSettings getSettings() {
        return settingsService.getSettings();
    }

    @PutMapping
    public SchoolSettings updateSettings(@RequestBody SchoolSettings settings) {
        return settingsService.updateSettings(settings);
    }
}
