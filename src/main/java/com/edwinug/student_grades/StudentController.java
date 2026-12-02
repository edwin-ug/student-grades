package com.edwinug.student_grades;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET ALL STUDENTS
    @GetMapping("/students")
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // GET ONE STUDENT
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Integer id){
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        Student savedStudent = repository.save(student);
        return ResponseEntity.status(201).body(savedStudent);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Student> deleteStudentById(@PathVariable Integer id){
        repository.deleteById(id);
        return ResponseEntity.noContent().build();

    }
}
