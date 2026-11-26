package com.school.backend.service;

import com.school.backend.entity.Homework;
import java.util.List;

public interface HomeworkService {
    Homework createHomework(Homework homework);
    List<Homework> getAllHomework();
    List<Homework> getHomeworkByClass(String className);
    Homework getHomeworkById(Long id);
    Homework updateHomework(Long id, Homework homework);
    void deleteHomework(Long id);
}
