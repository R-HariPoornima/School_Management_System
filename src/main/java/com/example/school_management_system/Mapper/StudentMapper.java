package com.example.school_management_system.Mapper;

import com.example.school_management_system.dto.*;
import com.example.school_management_system.model.Address;
import com.example.school_management_system.model.Club;
import com.example.school_management_system.model.Student;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class StudentMapper {

    // Entity → Full Response
    public static StudentResponse toResponse(Student student) {
        if (Objects.isNull(student)) return null;

        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .address(AddressMapper.toResponse(student.getAddress()))
                .classroom(ClassroomMapper.toSimpleResponse(student.getClassroom()))
                .clubNames(
                        student.getClubs() != null
                                ? student.getClubs().stream()
                                .map(Club::getClubName)
                                .collect(Collectors.toSet())
                                : null
                )
                .build();
    }

    // Entity → Post Response (no classroom info)
    public static StudentPostResponse toPostResponse(Student student) {
        if (Objects.isNull(student)) return null;

        return StudentPostResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .address(AddressMapper.toResponse(student.getAddress()))
                .clubNames(
                        student.getClubs() != null
                                ? student.getClubs().stream()
                                .map(Club::getClubName)
                                .collect(Collectors.toList())
                                : null
                )
                .build();
    }

    // Entity → Simple Response (only id + name)
    public static StudentSimpleResponse toSimpleResponse(Student student) {
        if (Objects.isNull(student)) return null;

        return StudentSimpleResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .build();
    }

    // Entity → Address-only Response
    public static StudentAddressResponse toAddressResponse(Student student) {
        if (Objects.isNull(student)) return null;

        return StudentAddressResponse.builder()
                .name(student.getName())
                .address(AddressMapper.toResponse(student.getAddress()))
                .build();
    }

    // Entity → Room Response (matches StudentRoomResponse DTO)
    public static StudentRoomResponse toRoomResponse(Student student) {
        if (Objects.isNull(student)) return null;

        return StudentRoomResponse.builder()
                .name(student.getName())
                .roomNumber(
                        student.getClassroom() != null
                                ? student.getClassroom().getRoomNumber()
                                : null
                )
                .build();
    }

    // Request → Entity
    public static Student toEntity(StudentPostRequest dto, Set<Club> clubs) {
        if (Objects.isNull(dto)) return null;

        Address address = dto.getAddress() != null ? AddressMapper.toEntity(dto.getAddress()) : null;

        Student student = Student.builder()
                .name(dto.getName())
                .address(address)
                .clubs(clubs)
                .build();

        // Bidirectional relationship handling
        if (address != null) {
            address.setStudent(student);
        }
        if (clubs != null) {
            for (Club club : clubs) {
                club.getStudents().add(student);
            }
        }

        return student;
    }
}
