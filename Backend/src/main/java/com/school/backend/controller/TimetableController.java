package com.school.backend.controller;

import com.school.backend.entity.Timetable;
import com.school.backend.service.TimetableService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
@CrossOrigin(origins = "*")
public class TimetableController {

    private final TimetableService timetableService;

    public TimetableController(TimetableService timetableService) {
        this.timetableService = timetableService;
    }

    @PostMapping
    public Timetable createEntry(@RequestBody Timetable timetable) {
        return timetableService.createEntry(timetable);
    }

    @GetMapping
    public List<Timetable> getAll(@RequestParam(required = false) String className,
                                  @RequestParam(required = false) String teacherName) {
        if (className != null && !className.isEmpty()) {
            return timetableService.getTimetableByClass(className);
        }
        if (teacherName != null && !teacherName.isEmpty()) {
            return timetableService.getTimetableByTeacher(teacherName);
        }
        return timetableService.getAllEntries();
    }

    @DeleteMapping("/{id}")
    public String deleteEntry(@PathVariable Long id) {
        timetableService.deleteEntry(id);
        return "Timetable entry deleted successfully";
    }
}
