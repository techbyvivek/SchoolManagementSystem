package com.school.backend.service;

import com.school.backend.dto.DashboardStatsDTO;
import com.school.backend.entity.Attendance;
import com.school.backend.entity.Fee;
import com.school.backend.entity.FeePayment;
import com.school.backend.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final SchoolClassRepository classRepository;
    private final BookRepository bookRepository;
    private final FeeRepository feeRepository;
    private final FeePaymentRepository feePaymentRepository;
    private final AttendanceRepository attendanceRepository;
    private final NoticeRepository noticeRepository;
    private final BookIssueRepository bookIssueRepository;

    public DashboardServiceImpl(StudentRepository studentRepository,
                                TeacherRepository teacherRepository,
                                SchoolClassRepository classRepository,
                                BookRepository bookRepository,
                                FeeRepository feeRepository,
                                FeePaymentRepository feePaymentRepository,
                                AttendanceRepository attendanceRepository,
                                NoticeRepository noticeRepository,
                                BookIssueRepository bookIssueRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.classRepository = classRepository;
        this.bookRepository = bookRepository;
        this.feeRepository = feeRepository;
        this.feePaymentRepository = feePaymentRepository;
        this.attendanceRepository = attendanceRepository;
        this.noticeRepository = noticeRepository;
        this.bookIssueRepository = bookIssueRepository;
    }

    @Override
    public DashboardStatsDTO getStats() {
        long totalStudents = studentRepository.count();
        long totalTeachers = teacherRepository.count();
        long totalClasses = classRepository.count();
        long totalBooks = bookRepository.count();

        double totalCollected = feePaymentRepository.findAll().stream()
                .mapToDouble(p -> p.getAmountPaid() != null ? p.getAmountPaid() : 0.0)
                .sum();

        double totalPending = feeRepository.findAll().stream()
                .mapToDouble(f -> f.getBalance() != null ? f.getBalance() : 0.0)
                .sum();

        String today = LocalDate.now().toString();
        List<Attendance> todayAttendance = attendanceRepository.findByDate(today);
        long presentCount = todayAttendance.stream()
                .filter(a -> "Present".equalsIgnoreCase(a.getStatus()))
                .count();

        long activeNotices = noticeRepository.findByStatus("Published").size();
        long issuedBooks = bookIssueRepository.findByStatus("Issued").size();

        return new DashboardStatsDTO(
                totalStudents,
                totalTeachers,
                totalClasses,
                totalBooks,
                totalCollected,
                totalPending,
                presentCount,
                todayAttendance.size(),
                activeNotices,
                issuedBooks
        );
    }
}
