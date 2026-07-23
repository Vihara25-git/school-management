package com.sgic.task2.repository;

import com.sgic.task2.entities.StudentProfiles;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentProfilesRepository extends JpaRepository<StudentProfiles, Long> {
}
