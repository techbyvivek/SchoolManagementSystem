package com.school.backend.service;

import com.school.backend.entity.SchoolClass;
import java.util.List;

public interface SchoolClassService {
    SchoolClass createClass(SchoolClass schoolClass);
    List<SchoolClass> getAllClasses();
    SchoolClass getClassById(Long id);
    SchoolClass updateClass(Long id, SchoolClass schoolClass);
    void deleteClass(Long id);
}
