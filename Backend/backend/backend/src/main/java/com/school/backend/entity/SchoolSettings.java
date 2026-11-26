package com.school.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "school_settings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SchoolSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String schoolName = "EduSphere International School";
    private String schoolCode = "EDS-2026";
    private String email = "contact@example.com";
    private String phone = "0000000000";
    private String address = "Example Address";
    private String city = "Example City";
    private String state = "Example State";
    private String pincode = "000000";
    private String website = "https://example.com";
    private String academicYear = "2026-2027";
    private String currency = "₹";
    private String principalName = "Sample Principal";

    private LocalDateTime updatedAt = LocalDateTime.now();
}
