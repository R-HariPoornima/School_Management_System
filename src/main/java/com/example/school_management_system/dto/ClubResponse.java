package com.example.school_management_system.dto;

import lombok.*;
import java.util.Set;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClubResponse { //used to show id,name and students associated with the club
    private UUID id;
    private String clubName;
    private Set<UUID> studentIds;
}
