package com.sgic.task2.service;

import com.sgic.task2.dtos.StudentProfilesDtos;
import com.sgic.task2.entities.StudentProfiles;

import java.util.List;

public interface StudentProfilesService {
    StudentProfiles saveStudentProfiles(StudentProfilesDtos studentProfilesDtos);

    List<StudentProfiles> getAllStudentProfiles();

    StudentProfiles getStudentProfileById(Long id);

    StudentProfiles updateStudentProfile(Long id, StudentProfilesDtos studentProfilesDtos);

    void deleteStudentProfile(Long id);
}
