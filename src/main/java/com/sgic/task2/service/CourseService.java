package com.sgic.task2.service;

import com.sgic.task2.dtos.CourseDtos;
import com.sgic.task2.entities.Course;

import java.util.List;

public interface CourseService {
    Course saveCourse(CourseDtos courseDtos);

    List<Course> getAllCourses();

    Course getCourseById(Long id);

    Course updateCourse(Long id, CourseDtos courseDtos);

    void deleteCourse(Long id);
}
