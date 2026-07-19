package com.example.courseapi.repositories;

import com.example.courseapi.model.course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<course, Long> {   
}
