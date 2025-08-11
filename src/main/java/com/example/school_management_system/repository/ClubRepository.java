package com.example.school_management_system.repository;

import com.example.school_management_system.model.Club;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface ClubRepository extends JpaRepository<Club, UUID> {
    Optional<Club> findByClubName(String clubName);
Page<Club> findAll(Pageable pageable);


}
