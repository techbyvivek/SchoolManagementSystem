package com.school.backend.service;

import com.school.backend.entity.Timetable;
import java.util.List;

public interface TimetableService {
    Timetable createEntry(Timetable timetable);
    List<Timetable> getTimetableByClass(String className);
    List<Timetable> getTimetableByTeacher(String teacherName);
    List<Timetable> getAllEntries();
    void deleteEntry(Long id);
}
