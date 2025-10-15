package com.example.course_registration_system.repository;

import com.example.course_registration_system.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepo extends JpaRepository<Course, Integer> {
}
