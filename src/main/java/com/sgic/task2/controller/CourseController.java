package com.sgic.task2.controller;

import com.sgic.task2.dtos.CourseDtos;
import com.sgic.task2.entities.Course;
import com.sgic.task2.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @PostMapping
    public Course saveCourse(@RequestBody CourseDtos courseDtos){
        return courseService.saveCourse(courseDtos);
    }

    @GetMapping
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable("id") Long id){
        return courseService.getCourseById(id);

    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable("id") Long id,
                               @RequestBody CourseDtos courseDtos){
        return courseService.updateCourse(id, courseDtos);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable("id") Long id){
        courseService.deleteCourse(id);

        return "Course delete successfully.";
    }

}
