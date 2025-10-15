package com.example.course_registration_system.service;

import com.example.course_registration_system.model.Course;
import com.example.course_registration_system.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public List<Course> availableCourses() {
        return courseRepo.findAll();
    }
}
