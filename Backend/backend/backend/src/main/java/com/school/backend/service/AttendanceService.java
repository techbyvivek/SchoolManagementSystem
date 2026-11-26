package com.school.backend.service;

import com.school.backend.entity.Attendance;
import java.util.List;

public interface AttendanceService {
    Attendance markAttendance(Attendance attendance);
    List<Attendance> markBatchAttendance(List<Attendance> attendances);
    List<Attendance> getAttendanceByDateAndClass(String date, String className);
    List<Attendance> getAttendanceByStudent(Long studentId);
    List<Attendance> getAllAttendance();
}
