package com.school.backend.service;

import com.school.backend.entity.SchoolSettings;

public interface SchoolSettingsService {
    SchoolSettings getSettings();
    SchoolSettings updateSettings(SchoolSettings settings);
}
