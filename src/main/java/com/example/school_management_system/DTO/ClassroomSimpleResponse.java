package com.example.school_management_system.DTO;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class ClassroomSimpleResponse {//used in GET to show only the classRoom associated with students
    private Long roomNumber;
}
