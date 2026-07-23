package com.sgic.task2.entities;

public class Employee {
    private Long id;
    private String name;

    public Employee(Long id, String name){
        this.id = id;
        this.name = name;
    }

    public Long getId(){
        return  id;
    }

    public String getName(){
        return name;
    }
}
