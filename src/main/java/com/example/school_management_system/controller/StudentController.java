package com.example.school_management_system.controller;

import com.example.school_management_system.DTO.*;
import com.example.school_management_system.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Get all students
    @GetMapping("/all")
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        return ResponseEntity.ok(studentService.getStudents());
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable UUID id) {
        StudentResponse dto = studentService.getStudentById(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    // Add a new student
    @PostMapping("/add")
    public ResponseEntity<StudentPostResponse> addStudent(@Valid @RequestBody StudentPostRequest studentPostRequest) {
        return ResponseEntity.ok(studentService.addStudent(studentPostRequest));
    }

    // Update student by ID
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable UUID id,
            @RequestBody StudentPostRequest studentPostRequest) {

        StudentResponse updated = studentService.updateStudent(id, studentPostRequest);

        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete student by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable UUID id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    // Search students by city
    @GetMapping("/by-city")
    public ResponseEntity<List<StudentAddressResponse>> getStudentsByCity(@RequestParam("city") String city) {
        return ResponseEntity.ok(studentService.getStudentsByCity(city));
    }

    // Search students by room number
    @GetMapping("/by-room")
    public ResponseEntity<List<StudentRoomResponse>> getStudentsByRoom(@RequestParam("roomNumber") Long roomNumber) {
        return ResponseEntity.ok(studentService.getStudentsByRoomNumber(roomNumber));
    }

    // Search students by name prefix
    @GetMapping("/search/by-name-prefix")
    public ResponseEntity<List<StudentSimpleResponse>> getStudentsByNamePrefix(@RequestParam("letter") String letter) {
        return ResponseEntity.ok(studentService.getStudentsByNameStartingWith(letter));
    }

    // Pagination + sorting
    @GetMapping("/paginated")
    public ResponseEntity<Page<StudentSimpleResponse>> getPaginatedStudents(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        return ResponseEntity.ok(studentService.getPaginatedStudentsSorted(page, size, sortBy));
    }
}
