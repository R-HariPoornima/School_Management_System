package com.example.school_management_system.repository;


import com.example.school_management_system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {

}
