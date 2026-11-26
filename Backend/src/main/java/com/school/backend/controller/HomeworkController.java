package com.school.backend.controller;

import com.school.backend.entity.Homework;
import com.school.backend.service.HomeworkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/homework")
@CrossOrigin(origins = "*")
public class HomeworkController {

    private final HomeworkService homeworkService;

    public HomeworkController(HomeworkService homeworkService) {
        this.homeworkService = homeworkService;
    }

    @PostMapping
    public Homework createHomework(@RequestBody Homework homework) {
        return homeworkService.createHomework(homework);
    }

    @GetMapping
    public List<Homework> getAllHomework(@RequestParam(required = false) String className) {
        if (className != null && !className.isEmpty()) {
            return homeworkService.getHomeworkByClass(className);
        }
        return homeworkService.getAllHomework();
    }

    @GetMapping("/{id}")
    public Homework getHomeworkById(@PathVariable Long id) {
        return homeworkService.getHomeworkById(id);
    }

    @PutMapping("/{id}")
    public Homework updateHomework(@PathVariable Long id, @RequestBody Homework homework) {
        return homeworkService.updateHomework(id, homework);
    }

    @DeleteMapping("/{id}")
    public String deleteHomework(@PathVariable Long id) {
        homeworkService.deleteHomework(id);
        return "Homework deleted successfully";
    }
}
