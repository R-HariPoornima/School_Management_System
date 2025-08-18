package com.example.school_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentSimpleResponse {//used to get id and name used in studentsnamestartingwith,getpaginatedstudentsorted,classroom(to display the students)
    private UUID id;
    private String name;
}

