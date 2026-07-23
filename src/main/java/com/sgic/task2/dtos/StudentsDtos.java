package com.sgic.task2.dtos;

import lombok.Data;

import java.util.List;

@Data
public class StudentsDtos {

    private String firstName;
    private String lastName;
    private String email;
    private Integer age;

    // Foreign key for School
    private Long school_id;

    // One-to-One relationship
    private Long student_profile_id;

    // Many-to-Many relationship
    private List<Long> course_id;

}
