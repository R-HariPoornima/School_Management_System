package com.example.school_management_system.controller;

import com.example.school_management_system.dto.ClubRequest;
import com.example.school_management_system.dto.ClubResponse;
import com.example.school_management_system.service.ClubService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clubs")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;

    @PostMapping("/add")
    public ResponseEntity<ClubResponse> addClub(@RequestBody ClubRequest dto) {
        return ResponseEntity.ok(clubService.saveClub(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClubResponse>> getAll() {
        return ResponseEntity.ok(clubService.getAllClubs());
    }

    @PutMapping("/{clubId}/assign-students")
    public ResponseEntity<ClubResponse> assignStudentsToClub(
            @PathVariable UUID clubId,
            @RequestBody List<UUID> studentIds) {
        ClubResponse updated = clubService.assignStudents(clubId, studentIds);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{clubId}")
    public ResponseEntity<Void> deleteClub(@PathVariable UUID clubId) {
        clubService.deleteClub(clubId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginatedClub")
    public ResponseEntity<Page<ClubResponse>> getAllPaginatedClub(@RequestParam int page, @RequestParam int size) {
        Page<ClubResponse> clubpage = clubService.getPaginatedClub(page, size);
        return ResponseEntity.ok(clubpage);
    }
}
