package com.school.backend.repository;

import com.school.backend.entity.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
    List<Timetable> findByClassName(String className);
    List<Timetable> findByTeacherName(String teacherName);
    List<Timetable> findByClassNameAndDayOfWeek(String className, String dayOfWeek);
}
