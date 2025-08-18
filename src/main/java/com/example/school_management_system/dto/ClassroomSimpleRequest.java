package com.example.school_management_system.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class ClassroomSimpleRequest {
    private Long roomNumber;
}
