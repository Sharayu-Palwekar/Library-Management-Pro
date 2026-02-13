package com.library.librarymanager.repository;

import com.library.librarymanager.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findAll();

    Student save(Student student);

    Student findByNameIgnoreCase(String name);

    Student findByStudentId(Integer studentId);

    void deleteById(Integer studentId);


}
