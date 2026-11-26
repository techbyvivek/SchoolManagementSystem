package com.school.backend.service;

import com.school.backend.entity.Teacher;
import com.school.backend.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    @Override
    public Teacher updateTeacher(Long id, Teacher teacher) {
        Teacher existing = getTeacherById(id);

        if (teacher.getFirstName() != null) existing.setFirstName(teacher.getFirstName());
        if (teacher.getLastName() != null) existing.setLastName(teacher.getLastName());
        if (teacher.getEmployeeId() != null) existing.setEmployeeId(teacher.getEmployeeId());
        if (teacher.getDateOfBirth() != null) existing.setDateOfBirth(teacher.getDateOfBirth());
        if (teacher.getGender() != null) existing.setGender(teacher.getGender());
        if (teacher.getPhone() != null) existing.setPhone(teacher.getPhone());
        if (teacher.getEmail() != null) existing.setEmail(teacher.getEmail());
        if (teacher.getJoiningDate() != null) existing.setJoiningDate(teacher.getJoiningDate());
        if (teacher.getQualification() != null) existing.setQualification(teacher.getQualification());
        if (teacher.getExperience() != null) existing.setExperience(teacher.getExperience());
        if (teacher.getDepartment() != null) existing.setDepartment(teacher.getDepartment());
        if (teacher.getSubject() != null) existing.setSubject(teacher.getSubject());
        if (teacher.getClasses() != null) existing.setClasses(teacher.getClasses());
        if (teacher.getStatus() != null) existing.setStatus(teacher.getStatus());
        if (teacher.getSalary() != null) existing.setSalary(teacher.getSalary());

        return teacherRepository.save(existing);
    }

    @Override
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
