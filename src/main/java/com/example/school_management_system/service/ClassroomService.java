package com.example.school_management_system.service;

import com.example.school_management_system.dto.ClassroomRequest;
import com.example.school_management_system.dto.ClassroomResponse;
import com.example.school_management_system.Mapper.ClassroomMapper;
import com.example.school_management_system.repository.ClassroomRepository;
import com.example.school_management_system.repository.StudentRepository;
import com.example.school_management_system.model.Classroom;
import com.example.school_management_system.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepository;

    @Autowired
    private StudentRepository studentRepository;

    public List<ClassroomResponse> getAllClassrooms() {
        return classroomRepository.findAll().stream()
                .map(ClassroomMapper::toResponse)
                .toList();
    }

    public Optional<ClassroomResponse> getClassroomById(UUID id) {
        return classroomRepository.findById(id)
                .map(ClassroomMapper::toResponse);
    }

    public ClassroomResponse addClassroom(ClassroomRequest dto) {
        Classroom classroom = ClassroomMapper.toEntity(dto);
        Classroom saved = classroomRepository.save(classroom);
        return ClassroomMapper.toResponse(saved);
    }

    public void deleteClassroom(UUID id) {
        classroomRepository.deleteById(id);
    }

    public ClassroomResponse updateClassroom(UUID id, ClassroomRequest dto) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        classroom.setRoomNumber(dto.getRoomNumber());
        return ClassroomMapper.toResponse(classroomRepository.save(classroom));
    }

    public ClassroomResponse assignStudentsToClassroom(UUID classroomId, List<UUID> studentIds) {
        Classroom classroom = classroomRepository.findById(classroomId)
                .orElseThrow(() -> new RuntimeException("Classroom not found"));

        List<Student> students = studentRepository.findAllById(studentIds);
        for (Student student : students) {
            student.setClassroom(classroom);
        }

        studentRepository.saveAll(students);
        classroom.setStudents(students);
        classroomRepository.save(classroom);

        Classroom updatedClassroom = classroomRepository.findById(classroomId)
                .orElseThrow(() -> new RuntimeException("Classroom not found after update"));

        return ClassroomMapper.toResponse(updatedClassroom);
    }

    public Page<ClassroomResponse> getPaginatedClassRoom(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return classroomRepository.findAll(pageable).map(ClassroomMapper::toResponse);
    }
}
