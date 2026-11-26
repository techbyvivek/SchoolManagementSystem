package com.school.backend.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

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

    private String dateOfBirth;
    private String gender;
    private String bloodGroup;

    @Column(unique = true)
    private String admissionNumber;

    @JsonProperty("admission")
    public String getAdmission() {
        return admissionNumber;
    }

    public void setAdmission(String admission) {
        this.admissionNumber = admission;
    }

    private String rollNumber;

    @JsonProperty("roll")
    public String getRoll() {
        return rollNumber;
    }

    public void setRoll(String roll) {
        this.rollNumber = roll;
    }

    private String className;
    private String academicYear;

    private String parentName;

    @JsonProperty("parent")
    public String getParent() {
        return parentName;
    }

    public void setParent(String parent) {
        this.parentName = parent;
    }

    private String relationship;
    private String parentPhone;

    @JsonProperty("phone")
    public String getPhone() {
        return parentPhone;
    }

    public void setPhone(String phone) {
        this.parentPhone = phone;
    }

    private String parentEmail;

    @JsonProperty("email")
    public String getEmail() {
        return parentEmail;
    }

    public void setEmail(String email) {
        this.parentEmail = email;
    }

    private String address;
    private String city;
    private String state;
    private String pincode;

    private String attendance = "100%";
    private String performance = "Good";
    private String status = "active"; // active, inactive

    private LocalDateTime createdAt = LocalDateTime.now();
}
