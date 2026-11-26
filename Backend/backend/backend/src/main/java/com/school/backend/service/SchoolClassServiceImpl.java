package com.school.backend.service;

import com.school.backend.entity.SchoolClass;
import com.school.backend.repository.SchoolClassRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolClassServiceImpl implements SchoolClassService {

    private final SchoolClassRepository classRepository;

    public SchoolClassServiceImpl(SchoolClassRepository classRepository) {
        this.classRepository = classRepository;
    }

    @Override
    public SchoolClass createClass(SchoolClass schoolClass) {
        return classRepository.save(schoolClass);
    }

    @Override
    public List<SchoolClass> getAllClasses() {
        return classRepository.findAll();
    }

    @Override
    public SchoolClass getClassById(Long id) {
        return classRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Class not found with id: " + id));
    }

    @Override
    public SchoolClass updateClass(Long id, SchoolClass schoolClass) {
        SchoolClass existing = getClassById(id);
        if (schoolClass.getClassName() != null) existing.setClassName(schoolClass.getClassName());
        if (schoolClass.getGrade() != null) existing.setGrade(schoolClass.getGrade());
        if (schoolClass.getSection() != null) existing.setSection(schoolClass.getSection());
        if (schoolClass.getClassTeacher() != null) existing.setClassTeacher(schoolClass.getClassTeacher());
        if (schoolClass.getRoomNumber() != null) existing.setRoomNumber(schoolClass.getRoomNumber());
        if (schoolClass.getCapacity() != null) existing.setCapacity(schoolClass.getCapacity());
        if (schoolClass.getStudentCount() != null) existing.setStudentCount(schoolClass.getStudentCount());
        if (schoolClass.getStatus() != null) existing.setStatus(schoolClass.getStatus());
        return classRepository.save(existing);
    }

    @Override
    public void deleteClass(Long id) {
        classRepository.deleteById(id);
    }
}
