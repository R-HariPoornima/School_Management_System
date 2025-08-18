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
public class ClassroomResponse { //used to get classroom id,number and students associated with classroom
    private UUID id;
    private Long roomNumber;
    private List<StudentSimpleResponse> students;
}
