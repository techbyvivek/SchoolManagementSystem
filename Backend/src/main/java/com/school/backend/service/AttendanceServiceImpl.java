package com.school.backend.service;

import com.school.backend.entity.Attendance;
import com.school.backend.repository.AttendanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public Attendance markAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> markBatchAttendance(List<Attendance> attendances) {
        return attendanceRepository.saveAll(attendances);
    }

    @Override
    public List<Attendance> getAttendanceByDateAndClass(String date, String className) {
        return attendanceRepository.findByDateAndClassName(date, className);
    }

    @Override
    public List<Attendance> getAttendanceByStudent(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }
}
