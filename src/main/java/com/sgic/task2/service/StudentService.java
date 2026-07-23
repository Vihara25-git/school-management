package com.sgic.task2.service;

import com.sgic.task2.dtos.StudentsDtos;
import com.sgic.task2.entities.Students;

import java.util.List;

public interface StudentService {
    Students saveStudents(StudentsDtos studentsDtos);

    List<Students> getAllStudents();

    Students getStudentById(Long id);

    Students updateStudent(Long id, StudentsDtos studentsDtos);

    void deleteStudent(Long id);
}
