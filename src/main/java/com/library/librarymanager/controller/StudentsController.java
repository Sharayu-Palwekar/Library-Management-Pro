package com.library.librarymanager.controller;


import com.library.librarymanager.model.Student;
import com.library.librarymanager.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentsController {

    @Autowired
    private LibraryService libraryService;

    @RequestMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllStudents() {
        try {
            List<Student> ListOfStudents = libraryService.getAllStudents();
            Map<String,Object> response = new HashMap();
            response.put("message", "All students in the library");
            response.put("students", ListOfStudents);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to retrieve students: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @RequestMapping("/id")
    public ResponseEntity<Map<String, Object>> getStudentById(@RequestParam int Id) {
        try {
            Student student = libraryService.getStudentById(Id);
            Map<String,Object> response = new HashMap();
            response.put("message", "Found this student");
            response.put("student", student);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to retrieve students: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @RequestMapping("/name")
    public ResponseEntity<Map<String, Object>> getStudentByName(@RequestParam String name){
        try {
            Student student = libraryService.getStudentByName(name);
            Map<String,Object> response = new HashMap();
            response.put("message", "Found this student");
            response.put("student", student);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to retrieve student: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addStudent(@RequestBody Student student) {
        try {
            Student addedStudent = libraryService.addStudent(student);
            Map<String,Object> response = new HashMap();
            response.put("message", "Found this student");
            response.put("student", addedStudent);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to add student: " + e.getMessage());
            return ResponseEntity.status(400).body(response);
        }
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Map<String,Object>> updateStudent(@RequestParam int id, @RequestBody Map<String, Object> updates) {
        try {
            Student student = libraryService.updateStudentDetails(id, updates);
            Map<String, Object> response = new HashMap();
            response.put("message", "Student details updated successfully");
            response.put("student", student);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to update student: " + e.getMessage());
            return ResponseEntity.status(400).body(response);
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Map<String,Object>> deleteStudent(@RequestParam int id) {
        try {
            libraryService.deleteStudent(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Student deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = Map.of("error", "Failed to delete student: " + e.getMessage());
            return ResponseEntity.status(400).body(response);
        }
    }
    /* TODO: 1. Get all students
                2. Get student by id
                3. Get student by name
                4. Add a new student
                5. Update student details
                6. Delete a student
     */
}
