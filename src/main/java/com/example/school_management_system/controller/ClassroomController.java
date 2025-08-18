package com.example.school_management_system.controller;

import com.example.school_management_system.dto.ClassroomRequest;
import com.example.school_management_system.dto.ClassroomResponse;
import com.example.school_management_system.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/classroom")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    @GetMapping("/all")
    public List<ClassroomResponse> getAllClassroom() {
        return classroomService.getAllClassrooms();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassroomResponse> getClassroomById(@PathVariable UUID id) {
        Optional<ClassroomResponse> classroom = classroomService.getClassroomById(id);
        return classroom.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/add")
    public ResponseEntity<ClassroomResponse> addClassroom(@RequestBody ClassroomRequest dto) {
        ClassroomResponse saved = classroomService.addClassroom(dto);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClassroom(@PathVariable UUID id) {
        classroomService.deleteClassroom(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<ClassroomResponse> updateClassroom(@PathVariable UUID id, @RequestBody ClassroomRequest dto) {
        ClassroomResponse updated = classroomService.updateClassroom(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{classroomId}/assign-students")
    public ResponseEntity<ClassroomResponse> assignStudentsToClassroom(@PathVariable UUID classroomId,
                                                                       @RequestBody List<UUID> studentIds) {
        ClassroomResponse updated = classroomService.assignStudentsToClassroom(classroomId, studentIds);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/paginatedClassroom")
    public ResponseEntity<Page<ClassroomResponse>> getPaginatedClassroom(@RequestParam int page, @RequestParam int size) {
        Page<ClassroomResponse> cp = classroomService.getPaginatedClassRoom(page, size);
        return ResponseEntity.ok(cp);
    }
}
