package com.example.course_registration_system.model;

import jakarta.persistence.*;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Course {

    @Id
    private int courseId;
    private String courseName;
    private String courseTrainer;
    private int courseDuration;
}
