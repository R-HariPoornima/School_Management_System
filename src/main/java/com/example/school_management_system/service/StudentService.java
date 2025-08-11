package com.example.school_management_system.service;

import com.example.school_management_system.DTO.*;
import com.example.school_management_system.Mapper.StudentMapper;
import com.example.school_management_system.model.Address;
import com.example.school_management_system.model.Club;
import com.example.school_management_system.model.Student;
import com.example.school_management_system.repository.AddressRepository;
import com.example.school_management_system.repository.ClubRepository;
import com.example.school_management_system.repository.StudentRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Tuple;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    @PersistenceContext
    private final EntityManager entityManager;

    private final StudentRepository studentRepository;
    private final ClubRepository clubRepository;
    private final AddressRepository addressRepository;
    // Create Student
    public StudentPostResponse addStudent(StudentPostRequest dto) {
        Set<Club> clubs = new HashSet<>();

        if (dto.getClubNames() != null) {
            for (String clubName : dto.getClubNames()) {
                Club club = clubRepository.findByClubName(clubName)
                        .orElseGet(() -> clubRepository.save(
                                Club.builder().clubName(clubName).students(new HashSet<>()).build()
                        ));
                clubs.add(club);
            }
        }

        Student student = StudentMapper.toEntity(dto, clubs);
        Student savedStudent = studentRepository.save(student);
        return StudentMapper.toPostResponse(savedStudent); // post-create mapping
    }

    // Get All Students (full detail)
    public List<StudentResponse> getStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentMapper::toResponse)
                .collect(Collectors.toList());
    }

    // Get Student by ID (full detail)
    public StudentResponse getStudentById(UUID id) {
        return studentRepository.findById(id)
                .map(StudentMapper::toResponse)
                .orElse(null);
    }

    // Update Student
    // In StudentService
    public StudentResponse updateStudent(UUID id, StudentPostRequest dto) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        if (dto.getName() != null) {
            existingStudent.setName(dto.getName());
        }

        if (dto.getAddress() != null) {
            Address address = Address.builder()
                    .id(dto.getAddress().getId())
                    .street(dto.getAddress().getStreet())
                    .city(dto.getAddress().getCity())
                    .state(dto.getAddress().getState())
                    .build();

            address = addressRepository.save(address);
            existingStudent.setAddress(address);
        }

        if (dto.getClubNames() != null) {
            // Remove from old clubs
            if (existingStudent.getClubs() != null) {
                for (Club club : existingStudent.getClubs()) {
                    club.getStudents().remove(existingStudent);
                }
            }

            // Add to new clubs
            Set<Club> newClubs = dto.getClubNames().stream()
                    .map(clubName -> clubRepository.findByClubName(clubName)
                            .orElseThrow(() -> new RuntimeException("Club not found: " + clubName)))
                    .collect(Collectors.toSet());

            existingStudent.setClubs(newClubs);
            for (Club club : newClubs) {
                club.getStudents().add(existingStudent);
            }
        }

        Student saved = studentRepository.save(existingStudent);
        return StudentMapper.toResponse(saved);
    }

    // Delete Student
    public void deleteStudent(UUID id) {
        studentRepository.deleteById(id);
    }

    // Query: Students by City
    public List<StudentAddressResponse> getStudentsByCity(String city) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Student> query = cb.createQuery(Student.class);
        Root<Student> studentRoot = query.from(Student.class);
        Join<Object, Object> addressJoin = studentRoot.join("address");

        query.select(studentRoot)
                .where(cb.equal(addressJoin.get("city"), city));

        List<Student> students = entityManager.createQuery(query).getResultList();

        return students.stream()
                .map(StudentMapper::toAddressResponse)
                .collect(Collectors.toList());
    }

    // Query: Students by Room Number
    public List<StudentRoomResponse> getStudentsByRoomNumber(Long roomNumber) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Student> query = cb.createQuery(Student.class);
        Root<Student> studentRoot = query.from(Student.class);
        Join<Object, Object> classroomJoin = studentRoot.join("classroom");

        query.select(studentRoot)
                .where(cb.equal(classroomJoin.get("roomNumber"), roomNumber));

        List<Student> students = entityManager.createQuery(query).getResultList();

        return students.stream()
                .map(StudentMapper::toRoomResponse)
                .collect(Collectors.toList());
    }

    // Query: Students by Name Prefix
    public List<StudentSimpleResponse> getStudentsByNameStartingWith(String letter) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tuple> query = cb.createTupleQuery();
        Root<Student> studentRoot = query.from(Student.class);

        query.select(cb.tuple(
                studentRoot.get("id").alias("id"),
                studentRoot.get("name").alias("name")
        )).where(cb.like(cb.lower(studentRoot.get("name")), letter.toLowerCase() + "%"));

        List<Tuple> results = entityManager.createQuery(query).getResultList();

        return results.stream()
                .map(tuple -> StudentSimpleResponse.builder()
                        .id(tuple.get("id", UUID.class))
                        .name(tuple.get("name", String.class))
                        .build())
                .collect(Collectors.toList());
    }

    // Pagination + Sorting
    public Page<StudentSimpleResponse> getPaginatedStudentsSorted(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<Student> studentPage = studentRepository.findAll(pageable);

        return studentPage.map(StudentMapper::toSimpleResponse);
    }
}
