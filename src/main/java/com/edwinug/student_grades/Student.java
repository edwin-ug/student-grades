package com.edwinug.student_grades;

import jakarta.persistence.*;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ElementCollection
    private List<Integer> grades;

    public Student(){
    }

    public Student(Integer id, String name, List<Integer> grades){
        this.name = name;
        this.grades = grades;
    }

    public Integer getId() { return id; }

    public String getName() {
        return name;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public double getAverage(){
        if (grades == null || grades.isEmpty()) return 0.0;
        return grades.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }
}
