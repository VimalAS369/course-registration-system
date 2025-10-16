package com.example.course_registration_system.controller;

import com.example.course_registration_system.model.Course;
import com.example.course_registration_system.model.CourseRegistry;
import com.example.course_registration_system.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    // Read the available courses
    @GetMapping("vimacademy/courses")
    public List<Course> availableCourses() {
        return courseService.availableCourses();
    }

    // Read the enrolled students
    @GetMapping("vimacademy/courses/enrolled")
    public List<CourseRegistry> enrolledStudents() {
        return courseService.enrolledStudents();
    }

    // Create the enrolled students
    @PostMapping("vimacademy/courses/register")
    public String enrollCourse(@RequestParam("name") String name,
                               @RequestParam("emailId") String emailId,
                               @RequestParam("courseName") String courseName) {
        return courseService.enrollCourse(name, emailId, courseName);
    }
}
