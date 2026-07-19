package com.example.courseapi.services;

import com.example.courseapi.model.course;
import com.example.courseapi.repositories.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<course> getAll() {
        return repository.findAll();
    }

    public course getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public course create(course course) {
        return repository.save(course);
    }

    public course update(Long id, course updated) {
        course course = getById(id);
        course.setName(updated.getName());
        course.setCode(updated.getCode());
        course.setDuration(updated.getDuration());
        course.setFee(updated.getFee());
        return repository.save(course);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}