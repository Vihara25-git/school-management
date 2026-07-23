package com.sgic.task2.service;

import com.sgic.task2.dtos.StudentProfilesDtos;
import com.sgic.task2.entities.StudentProfiles;
import com.sgic.task2.repository.StudentProfilesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StudentProfilesServiceImp implements StudentProfilesService {

    private final StudentProfilesRepository studentProfilesRepository;

    public StudentProfilesServiceImp(StudentProfilesRepository studentProfilesRepository) {
        this.studentProfilesRepository = studentProfilesRepository;
    }

    @Override
    public StudentProfiles saveStudentProfiles(StudentProfilesDtos studentProfilesDtos) {
        StudentProfiles studentProfiles = new StudentProfiles();

        studentProfiles.setBio(studentProfilesDtos.getBio());

        return studentProfilesRepository.save(studentProfiles);
    }

    @Override
    public List<StudentProfiles> getAllStudentProfiles() {
        return studentProfilesRepository.findAll();
    }

    @Override
    public StudentProfiles getStudentProfileById(Long id) {
        return studentProfilesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));
    }

    @Override
    public StudentProfiles updateStudentProfile(Long id, StudentProfilesDtos studentProfilesDtos) {

        StudentProfiles studentProfiles = studentProfilesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        studentProfiles.setBio(studentProfilesDtos.getBio());

        return studentProfilesRepository.save(studentProfiles);
    }


    @Override
    public void deleteStudentProfile(Long id){
        StudentProfiles studentProfiles = studentProfilesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student profile not found"));

        studentProfilesRepository.delete(studentProfiles);
    }
}
