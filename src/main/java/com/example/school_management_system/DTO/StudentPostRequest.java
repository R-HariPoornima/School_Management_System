package com.example.school_management_system.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentPostRequest {
    private UUID id;
    @NotBlank(message="Name is required")
    private String name;
    @Valid
    private AddressRequest address;
    @Size(min=1,message="At least one club must be provided")
    private List<String> clubNames;


}
