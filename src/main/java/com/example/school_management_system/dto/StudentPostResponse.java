package com.example.school_management_system.dto;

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
public class StudentPostResponse {//used to get id,name,address,clubnames(excluding classroom)
    private UUID id;
    private String name;
    private AddressResponse address;
    private List<String> clubNames;
}
