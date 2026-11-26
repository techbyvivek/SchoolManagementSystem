package com.school.backend.controller;

import com.school.backend.entity.Attendance;
import com.school.backend.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public Attendance markAttendance(@RequestBody Attendance attendance) {
        if (attendance.getDate() == null || attendance.getDate().isEmpty()) {
            attendance.setDate(LocalDate.now().toString());
        }
        return attendanceService.markAttendance(attendance);
    }

    @PostMapping("/batch")
    public List<Attendance> markBatchAttendance(@RequestBody List<Attendance> attendances) {
        String today = LocalDate.now().toString();
        attendances.forEach(a -> {
            if (a.getDate() == null || a.getDate().isEmpty()) {
                a.setDate(today);
            }
        });
        return attendanceService.markBatchAttendance(attendances);
    }

    @GetMapping
    public List<Attendance> getAttendance(
            @RequestParam(required = false) String date,
            @RequestParam(required = false) String className) {
        if (date != null && className != null) {
            return attendanceService.getAttendanceByDateAndClass(date, className);
        }
        return attendanceService.getAllAttendance();
    }

    @GetMapping("/student/{studentId}")
    public List<Attendance> getAttendanceByStudent(@PathVariable Long studentId) {
        return attendanceService.getAttendanceByStudent(studentId);
    }
}
