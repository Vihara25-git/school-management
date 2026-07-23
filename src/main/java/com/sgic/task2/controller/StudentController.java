package com.sgic.task2.controller;


import com.sgic.task2.dtos.StudentsDtos;
import com.sgic.task2.entities.Students;
import com.sgic.task2.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")

public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public Students saveStudents(@RequestBody StudentsDtos studentsDtos){
        return studentService.saveStudents(studentsDtos);
    }

    @GetMapping
    public List<Students> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Students getStudentById(@PathVariable("id") Long id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Students updateStudent(@PathVariable("id") Long id,
                                  @RequestBody StudentsDtos studentsDtos){
        return studentService.updateStudent(id, studentsDtos);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable("id") Long id){
        studentService.deleteStudent(id);

        return "Student delete successfully.";
    }
}
