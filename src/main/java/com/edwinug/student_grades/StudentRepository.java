package com.edwinug.student_grades;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    Student deleteStudentById(Integer id);

    Student getStudentById(Integer id);

}
