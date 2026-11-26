package com.school.backend.service;

import com.school.backend.entity.Subject;
import com.school.backend.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    @Override
    public Subject getSubjectById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found with id: " + id));
    }

    @Override
    public List<Subject> getSubjectsByClass(String className) {
        return subjectRepository.findByClassName(className);
    }

    @Override
    public Subject updateSubject(Long id, Subject subject) {
        Subject existing = getSubjectById(id);
        if (subject.getSubjectName() != null) existing.setSubjectName(subject.getSubjectName());
        if (subject.getSubjectCode() != null) existing.setSubjectCode(subject.getSubjectCode());
        if (subject.getClassName() != null) existing.setClassName(subject.getClassName());
        if (subject.getTeacherName() != null) existing.setTeacherName(subject.getTeacherName());
        if (subject.getType() != null) existing.setType(subject.getType());
        if (subject.getTotalMarks() != null) existing.setTotalMarks(subject.getTotalMarks());
        if (subject.getPassingMarks() != null) existing.setPassingMarks(subject.getPassingMarks());
        return subjectRepository.save(existing);
    }

    @Override
    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}
