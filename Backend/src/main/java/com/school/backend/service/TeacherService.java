package com.school.backend.service;

import com.school.backend.entity.Teacher;
import java.util.List;

public interface TeacherService {
    Teacher createTeacher(Teacher teacher);
    List<Teacher> getAllTeachers();
    Teacher getTeacherById(Long id);
    Teacher updateTeacher(Long id, Teacher teacher);
    void deleteTeacher(Long id);
}
