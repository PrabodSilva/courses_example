package com.example.courseapi.controllers;

import com.example.courseapi.model.course;
import com.example.courseapi.services.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService  service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public List<course> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public course getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<course> create(@RequestBody course course) {
        return ResponseEntity.status(201).body(service.create(course));
    }

    @PutMapping("/{id}")
    public course update(@PathVariable Long id, @RequestBody course  course) {
        return service.update(id, course);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}