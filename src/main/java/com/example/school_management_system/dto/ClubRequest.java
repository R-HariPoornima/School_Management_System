package com.example.school_management_system.dto;

import lombok.*;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClubRequest {
    private UUID id;
    private String clubName;
    private Set<UUID> studentIds;
}
