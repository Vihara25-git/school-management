package com.sgic.task2.dtos;

import lombok.Data;

import java.util.List;

@Data
public class CourseDtos {

    private String courseName;

    private List<Long> student_id;
}
