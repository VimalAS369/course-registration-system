package com.example.course_registration_system.controller;

import com.example.course_registration_system.model.Course;
import com.example.course_registration_system.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("vimacademy/courses")
    public List<Course> availableCourses() {
        return courseService.availableCourses();
    }
}
