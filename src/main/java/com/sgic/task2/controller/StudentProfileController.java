package com.sgic.task2.controller;

import com.sgic.task2.dtos.StudentProfilesDtos;
import com.sgic.task2.entities.StudentProfiles;
import com.sgic.task2.service.StudentProfilesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/studentProfiles")
public class StudentProfileController {

    private final StudentProfilesService studentProfilesService;

    public StudentProfileController(StudentProfilesService studentProfilesService){
        this.studentProfilesService = studentProfilesService;
    }

    @PostMapping
    public StudentProfiles saveStudentProfiles(@RequestBody StudentProfilesDtos studentProfilesDtos){
        return studentProfilesService.saveStudentProfiles(studentProfilesDtos);
    }

    @GetMapping
    public List<StudentProfiles> getAllStudentProfiles(){
        return studentProfilesService.getAllStudentProfiles();
    }

    @GetMapping("/{id}")
    public StudentProfiles getStudentProfileById(@PathVariable("id") Long id){
        return studentProfilesService.getStudentProfileById(id);
    }

    @PutMapping("/{id}")
    public StudentProfiles updateStudentProfile(@PathVariable("id") Long id,
                                                @RequestBody StudentProfilesDtos studentProfilesDtos){
        return studentProfilesService.updateStudentProfile(id, studentProfilesDtos);
    }

    @DeleteMapping("/{id}")
    public String deleteStudentProfile(@PathVariable("id") Long id){
        studentProfilesService.deleteStudentProfile(id);

        return "Student profile delete successfully.";
    }
}
