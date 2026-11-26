package com.school.backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "teachers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @JsonProperty("name")
    public String getName() {
        if (firstName == null && lastName == null) return "";
        return ((firstName != null ? firstName : "") + " " + (lastName != null ? lastName : "")).trim();
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            String[] parts = name.trim().split("\\s+", 2);
            this.firstName = parts[0];
            this.lastName = parts.length > 1 ? parts[1] : "";
        }
    }

    @Column(unique = true)
    private String employeeId;

    private String dateOfBirth;
    private String gender;
    private String phone;
    private String email;
    private String joiningDate;
    private String qualification;
    private String experience;
    private String department;
    private String subject;

    @Column(length = 500)
    private String classes; // e.g. "9-A, 9-B, 10-A"

    private String status = "active"; // active, on-leave, inactive
    private Double salary = 45000.0;

    private LocalDateTime createdAt = LocalDateTime.now();
}
