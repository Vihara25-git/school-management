package com.sgic.task2.service;

import com.sgic.task2.dtos.SchoolDtos;
import com.sgic.task2.entities.School;
import com.sgic.task2.repository.SchoolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolServiceImp implements SchoolService{

    private final SchoolRepository schoolRepository;

    public SchoolServiceImp(SchoolRepository schoolRepository){
        this.schoolRepository = schoolRepository;
    }

    @Override
    public School saveSchool(SchoolDtos schoolDtos){
        School school = new School();

        school.setName(schoolDtos.getName());

        return schoolRepository.save(school);
    }

    @Override
    public List<School> getAllSchool(){
        return schoolRepository.findAll();
    }

    @Override
    public School getSchoolById(Long id){
        return schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School not found"));
    }

    @Override
    public School updateSchool(Long id, SchoolDtos schoolDtos){

        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School not found"));

        school.setName(schoolDtos.getName());

        return schoolRepository.save(school);
    }

    @Override
    public void deleteSchool(Long id){
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("School not found"));

        schoolRepository.delete(school);
    }
}
