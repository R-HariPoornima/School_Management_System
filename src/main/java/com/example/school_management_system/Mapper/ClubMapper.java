package com.example.school_management_system.Mapper;

import com.example.school_management_system.DTO.ClubRequest;
import com.example.school_management_system.DTO.ClubResponse;
import com.example.school_management_system.model.Club;
import com.example.school_management_system.model.Student;

import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class ClubMapper {

    public static ClubResponse toResponse(Club club) {
        if (Objects.isNull(club)) return null;

        return ClubResponse.builder()
                .id(club.getId())
                .clubName(club.getClubName())
                .studentIds(
                        club.getStudents() != null ?
                                club.getStudents().stream().map(Student::getId).collect(Collectors.toSet()) :
                                null
                )
                .build();
    }

    public static Club toEntity(ClubRequest dto, Set<Student> students) {
        if (Objects.isNull(dto)) return null;

        return Club.builder()
                .clubName(dto.getClubName())
                .students(students)
                .build();
    }
}
