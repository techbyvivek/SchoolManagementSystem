package com.school.backend.service;

import com.school.backend.entity.Homework;
import com.school.backend.repository.HomeworkRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    private final HomeworkRepository homeworkRepository;

    public HomeworkServiceImpl(HomeworkRepository homeworkRepository) {
        this.homeworkRepository = homeworkRepository;
    }

    @Override
    public Homework createHomework(Homework homework) {
        return homeworkRepository.save(homework);
    }

    @Override
    public List<Homework> getAllHomework() {
        return homeworkRepository.findAll();
    }

    @Override
    public List<Homework> getHomeworkByClass(String className) {
        return homeworkRepository.findByClassName(className);
    }

    @Override
    public Homework getHomeworkById(Long id) {
        return homeworkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Homework not found with id: " + id));
    }

    @Override
    public Homework updateHomework(Long id, Homework homework) {
        Homework existing = getHomeworkById(id);
        if (homework.getTitle() != null) existing.setTitle(homework.getTitle());
        if (homework.getDescription() != null) existing.setDescription(homework.getDescription());
        if (homework.getSubject() != null) existing.setSubject(homework.getSubject());
        if (homework.getClassName() != null) existing.setClassName(homework.getClassName());
        if (homework.getTeacherName() != null) existing.setTeacherName(homework.getTeacherName());
        if (homework.getAssignedDate() != null) existing.setAssignedDate(homework.getAssignedDate());
        if (homework.getDueDate() != null) existing.setDueDate(homework.getDueDate());
        if (homework.getStatus() != null) existing.setStatus(homework.getStatus());
        return homeworkRepository.save(existing);
    }

    @Override
    public void deleteHomework(Long id) {
        homeworkRepository.deleteById(id);
    }
}
