package com.school.backend.service;

import com.school.backend.entity.SchoolSettings;
import com.school.backend.repository.SchoolSettingsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SchoolSettingsServiceImpl implements SchoolSettingsService {

    private final SchoolSettingsRepository settingsRepository;

    public SchoolSettingsServiceImpl(SchoolSettingsRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    @Override
    public SchoolSettings getSettings() {
        return settingsRepository.findAll().stream().findFirst().orElseGet(() -> {
            SchoolSettings defaults = new SchoolSettings();
            return settingsRepository.save(defaults);
        });
    }

    @Override
    public SchoolSettings updateSettings(SchoolSettings settings) {
        SchoolSettings current = getSettings();
        if (settings.getSchoolName() != null) current.setSchoolName(settings.getSchoolName());
        if (settings.getSchoolCode() != null) current.setSchoolCode(settings.getSchoolCode());
        if (settings.getEmail() != null) current.setEmail(settings.getEmail());
        if (settings.getPhone() != null) current.setPhone(settings.getPhone());
        if (settings.getAddress() != null) current.setAddress(settings.getAddress());
        if (settings.getCity() != null) current.setCity(settings.getCity());
        if (settings.getState() != null) current.setState(settings.getState());
        if (settings.getPincode() != null) current.setPincode(settings.getPincode());
        if (settings.getWebsite() != null) current.setWebsite(settings.getWebsite());
        if (settings.getAcademicYear() != null) current.setAcademicYear(settings.getAcademicYear());
        if (settings.getCurrency() != null) current.setCurrency(settings.getCurrency());
        if (settings.getPrincipalName() != null) current.setPrincipalName(settings.getPrincipalName());
        current.setUpdatedAt(LocalDateTime.now());
        return settingsRepository.save(current);
    }
}
