package com.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jdk.jfr.Enabled;

// by JPA (jakarta) standard protocol among ORM framework
@Entity
//@Entity(name="xyz") // Class(Student) -> Entity(xyz) -> Col Name(xyz)
//@Table(name="xyz") // Class(Student) -> Entity(Student) -> Col Name(xyz)
public class Student {
    @Id
    private int id;
    private String name;
//    @Column(name="aaa")
    private int age;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name='" + name + '\'' + ", age=" + age + '}';
    }
}
