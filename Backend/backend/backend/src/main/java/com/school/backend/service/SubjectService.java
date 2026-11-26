package com.school.backend.service;

import com.school.backend.entity.Subject;
import java.util.List;

public interface SubjectService {
    Subject createSubject(Subject subject);
    List<Subject> getAllSubjects();
    Subject getSubjectById(Long id);
    List<Subject> getSubjectsByClass(String className);
    Subject updateSubject(Long id, Subject subject);
    void deleteSubject(Long id);
}
