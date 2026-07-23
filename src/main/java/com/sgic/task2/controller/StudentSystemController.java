package com.sgic.task2.controller;

import com.sgic.task2.service.StudentSystemService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class StudentSystemController {

    private final StudentSystemService studentSystemService;

    public StudentSystemController (StudentSystemService studentSystemService){
        this.studentSystemService = studentSystemService;
    }

    @GetMapping("/print")
    public String print(){
        return studentSystemService.getAppInfo();
    }


}
