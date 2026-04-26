package org.example.student.Model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    private String id;
    private String name;
    private int age;
    private char degree;
    private double GPA;
}
