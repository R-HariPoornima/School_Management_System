package com.example.school_management_system.service;

import com.example.school_management_system.DTO.ClubRequest;
import com.example.school_management_system.DTO.ClubResponse;
import com.example.school_management_system.Mapper.ClubMapper;
import com.example.school_management_system.repository.ClubRepository;
import com.example.school_management_system.repository.StudentRepository;
import com.example.school_management_system.model.Club;
import com.example.school_management_system.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private final StudentRepository studentRepository;

    public ClubResponse saveClub(ClubRequest dto) {
        Set<Student> students = new HashSet<>();
        if (dto.getStudentIds() != null) {
            students = new HashSet<>(studentRepository.findAllById(dto.getStudentIds()));
        }

        Club club = ClubMapper.toEntity(dto, students);

        // Maintain bidirectional relationship
        for (Student s : students) {
            s.getClubs().add(club);
        }

        Club saved = clubRepository.save(club);
        return ClubMapper.toResponse(saved);
    }

    public List<ClubResponse> getAllClubs() {
        return clubRepository.findAll()
                .stream()
                .map(ClubMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ClubResponse assignStudents(UUID clubId, List<UUID> studentIds) {
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("Club not found"));

        List<Student> students = studentRepository.findAllById(studentIds);

        for (Student student : students) {
            club.getStudents().add(student);
            student.getClubs().add(club);
        }

        Club saved = clubRepository.save(club);
        return ClubMapper.toResponse(saved);
    }

    public void deleteClub(UUID clubId) {
        Club club = clubRepository.findById(clubId)
                .orElseThrow(() -> new RuntimeException("Club not found with ID: " + clubId));

        for (Student student : club.getStudents()) {
            student.getClubs().remove(club);
        }

        clubRepository.delete(club);
    }

    public Page<ClubResponse> getPaginatedClub(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return clubRepository.findAll(pageable)
                .map(ClubMapper::toResponse);
    }
}
