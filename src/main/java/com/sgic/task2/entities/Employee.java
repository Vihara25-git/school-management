package com.sgic.task2.entities;

public class Employee {
    private Long id;
    private String name;
    private Integer age;

    public Employee(Long id, String name){
        this.id = id;
        this.name = name;
        this.age = age;

    }

    public Long getId(){
        return  id;
    }

    public String getName(){
        return name;
    }

    public Integer getAge(){
        return age;
    }
}
