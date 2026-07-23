package com.sgic.task2.service;

import com.sgic.task2.dtos.SchoolDtos;
import com.sgic.task2.entities.School;

import java.util.List;

public interface SchoolService {
    School saveSchool(SchoolDtos schoolDtos);

    List<School> getAllSchool();

    School getSchoolById(Long id);

    School updateSchool(Long id, SchoolDtos schoolDtos);

    void deleteSchool(Long id);
}
