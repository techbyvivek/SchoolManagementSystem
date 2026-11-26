package com.school.backend.controller;

import com.school.backend.entity.SchoolClass;
import com.school.backend.service.SchoolClassService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*")
public class SchoolClassController {

    private final SchoolClassService classService;

    public SchoolClassController(SchoolClassService classService) {
        this.classService = classService;
    }

    @PostMapping
    public SchoolClass createClass(@RequestBody SchoolClass schoolClass) {
        return classService.createClass(schoolClass);
    }

    @GetMapping
    public List<SchoolClass> getAllClasses() {
        return classService.getAllClasses();
    }

    @GetMapping("/{id}")
    public SchoolClass getClassById(@PathVariable Long id) {
        return classService.getClassById(id);
    }

    @PutMapping("/{id}")
    public SchoolClass updateClass(@PathVariable Long id, @RequestBody SchoolClass schoolClass) {
        return classService.updateClass(id, schoolClass);
    }

    @DeleteMapping("/{id}")
    public String deleteClass(@PathVariable Long id) {
        classService.deleteClass(id);
        return "Class deleted successfully";
    }
}
