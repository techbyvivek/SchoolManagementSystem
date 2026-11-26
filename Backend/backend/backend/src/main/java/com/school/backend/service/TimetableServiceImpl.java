package com.school.backend.service;

import com.school.backend.entity.Timetable;
import com.school.backend.repository.TimetableRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimetableServiceImpl implements TimetableService {

    private final TimetableRepository timetableRepository;

    public TimetableServiceImpl(TimetableRepository timetableRepository) {
        this.timetableRepository = timetableRepository;
    }

    @Override
    public Timetable createEntry(Timetable timetable) {
        return timetableRepository.save(timetable);
    }

    @Override
    public List<Timetable> getTimetableByClass(String className) {
        return timetableRepository.findByClassName(className);
    }

    @Override
    public List<Timetable> getTimetableByTeacher(String teacherName) {
        return timetableRepository.findByTeacherName(teacherName);
    }

    @Override
    public List<Timetable> getAllEntries() {
        return timetableRepository.findAll();
    }

    @Override
    public void deleteEntry(Long id) {
        timetableRepository.deleteById(id);
    }
}
