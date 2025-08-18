package com.example.school_management_system.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class StudentRequest {
    private UUID id;
    private String name;
    private AddressRequest address;
    private ClassroomSimpleRequest classroom;
    private Set<String> clubNames;

}
