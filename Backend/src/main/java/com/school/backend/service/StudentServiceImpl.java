package com.school.backend.service;

import com.school.backend.entity.Student;
import com.school.backend.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existingStudent = getStudentById(id);

        if (student.getFirstName() != null) existingStudent.setFirstName(student.getFirstName());
        if (student.getLastName() != null) existingStudent.setLastName(student.getLastName());
        if (student.getDateOfBirth() != null) existingStudent.setDateOfBirth(student.getDateOfBirth());
        if (student.getGender() != null) existingStudent.setGender(student.getGender());
        if (student.getBloodGroup() != null) existingStudent.setBloodGroup(student.getBloodGroup());
        if (student.getAdmissionNumber() != null) existingStudent.setAdmissionNumber(student.getAdmissionNumber());
        if (student.getRollNumber() != null) existingStudent.setRollNumber(student.getRollNumber());
        if (student.getClassName() != null) existingStudent.setClassName(student.getClassName());
        if (student.getAcademicYear() != null) existingStudent.setAcademicYear(student.getAcademicYear());
        if (student.getParentName() != null) existingStudent.setParentName(student.getParentName());
        if (student.getRelationship() != null) existingStudent.setRelationship(student.getRelationship());
        if (student.getParentPhone() != null) existingStudent.setParentPhone(student.getParentPhone());
        if (student.getParentEmail() != null) existingStudent.setParentEmail(student.getParentEmail());
        if (student.getAddress() != null) existingStudent.setAddress(student.getAddress());
        if (student.getCity() != null) existingStudent.setCity(student.getCity());
        if (student.getState() != null) existingStudent.setState(student.getState());
        if (student.getPincode() != null) existingStudent.setPincode(student.getPincode());
        if (student.getAttendance() != null) existingStudent.setAttendance(student.getAttendance());
        if (student.getPerformance() != null) existingStudent.setPerformance(student.getPerformance());
        if (student.getStatus() != null) existingStudent.setStatus(student.getStatus());

        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
