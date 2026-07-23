package com.sgic.task2.service;

import com.sgic.task2.dtos.StudentsDtos;
import com.sgic.task2.entities.Students;
import com.sgic.task2.repository.StudentsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImp implements StudentService{

    private final StudentsRepository studentsRepository;

    public StudentServiceImp(StudentsRepository studentsRepository){
        this.studentsRepository = studentsRepository;
    }

    @Override
    public Students saveStudents(StudentsDtos studentsDtos){
        Students students = new Students();

        students.setFirstName(studentsDtos.getFirstName());
        students.setLastName(studentsDtos.getLastName());
        students.setEmail(studentsDtos.getEmail());
        students.setAge(studentsDtos.getAge());

        return studentsRepository.save(students);
    }

    @Override
    public List<Students> getAllStudents(){
        return studentsRepository.findAll();
    }

    @Override
    public Students getStudentById(Long id){
        return studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

    }

    @Override
    public Students updateStudent(Long id, StudentsDtos studentsDtos){
        Students students = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        students.setFirstName(studentsDtos.getFirstName());
        students.setLastName(studentsDtos.getLastName());
        students.setEmail(studentsDtos.getEmail());
        students.setAge(studentsDtos.getAge());

        return studentsRepository.save(students);

    }

    @Override
    public void deleteStudent(Long id){
        Students students = studentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentsRepository.delete(students);
    }
}
