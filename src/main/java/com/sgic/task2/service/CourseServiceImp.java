package com.sgic.task2.service;

import com.sgic.task2.dtos.CourseDtos;
import com.sgic.task2.entities.Course;
import com.sgic.task2.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImp implements CourseService{

    private final CourseRepository courseRepository;

    public CourseServiceImp(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    @Override
    public Course saveCourse(CourseDtos courseDtos){
        Course course = new Course();

        course.setCourseName(courseDtos.getCourseName());

        return courseRepository.save(course);
    }

    @Override
    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id){
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

    }

    @Override
    public Course updateCourse(Long id, CourseDtos courseDtos){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setCourseName(courseDtos.getCourseName());

        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        courseRepository.delete(course);
    }

}
