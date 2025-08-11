package com.example.school_management_system.repository;

import com.example.school_management_system.model.Classroom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClassroomRepository extends JpaRepository<Classroom, UUID> {
      Page<Classroom> findAll(Pageable pageable);
}
