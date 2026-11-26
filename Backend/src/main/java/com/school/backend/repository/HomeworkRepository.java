package com.school.backend.repository;

import com.school.backend.entity.Homework;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HomeworkRepository extends JpaRepository<Homework, Long> {
    List<Homework> findByClassName(String className);
    List<Homework> findByTeacherName(String teacherName);
}
