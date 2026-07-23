package com.sgic.task2.controller;

import com.sgic.task2.dtos.SchoolDtos;
import com.sgic.task2.entities.School;
import com.sgic.task2.service.SchoolService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/school")
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService){
        this.schoolService = schoolService;
    }

    @PostMapping
    public School saveSchool(@RequestBody SchoolDtos schoolDtos){
        return schoolService.saveSchool(schoolDtos);
    }

    @GetMapping
    public List<School> getAllSchool(){
        return schoolService.getAllSchool();
    }

    @GetMapping("/{id}")
    public School getSchoolById(@PathVariable("id") Long id){
        return schoolService.getSchoolById(id);
    }

    @PutMapping("/{id}")
    public School updateSchool(@PathVariable("id") Long id,
                               @RequestBody SchoolDtos schoolDtos){
        return schoolService.updateSchool(id, schoolDtos);
    }

    @DeleteMapping("/{id}")
    public String deleteSchool(@PathVariable("id") Long id){
        schoolService.deleteSchool(id);
        return "School deleted successfully.";
    }
}
