package com.example.school_management_system.Mapper;

import com.example.school_management_system.DTO.ClassroomRequest;
import com.example.school_management_system.DTO.ClassroomResponse;
import com.example.school_management_system.DTO.ClassroomSimpleResponse;
import com.example.school_management_system.DTO.StudentSimpleResponse;
import com.example.school_management_system.model.Classroom;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ClassroomMapper {

    // Entity → Full Response
    public static ClassroomResponse toResponse(Classroom classroom) {
        if (Objects.isNull(classroom)) return null;

        List<StudentSimpleResponse> studentDTOs;
        if (classroom.getStudents() != null) {
            studentDTOs = classroom.getStudents().stream()
                    .map(StudentMapper::toSimpleResponse)
                    .collect(Collectors.toList());
        } else {
            studentDTOs = new ArrayList<>();
        }

        return ClassroomResponse.builder()
                .roomNumber(classroom.getRoomNumber())
                .students(studentDTOs)
                .build();
    }

    // Request → Entity
    public static Classroom toEntity(ClassroomRequest dto) {
        if (Objects.isNull(dto)) return null;
        return Classroom.builder()
                .id(dto.getId())
                .roomNumber(dto.getRoomNumber())
                .build();
    }

    // Entity → Simple Response
    public static ClassroomSimpleResponse toSimpleResponse(Classroom classroom) {
        if (Objects.isNull(classroom)) return null;
        return ClassroomSimpleResponse.builder()
                .roomNumber(classroom.getRoomNumber())
                .build();
    }
}
