package com.school.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDTO {
    private long totalStudents;
    private long totalTeachers;
    private long totalClasses;
    private long totalBooks;
    private double totalFeesCollected;
    private double totalPendingFees;
    private long todayAttendancePresent;
    private long todayAttendanceTotal;
    private long activeNotices;
    private long issuedBooks;
}
