package com.school.backend.repository;

import com.school.backend.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByDateAndClassName(String date, String className);
    List<Attendance> findByStudentId(Long studentId);
    List<Attendance> findByDate(String date);
}
