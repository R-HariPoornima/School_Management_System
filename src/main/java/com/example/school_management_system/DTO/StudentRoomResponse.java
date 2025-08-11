package com.example.school_management_system.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentRoomResponse {//used to get students associated with room (getstudentsbyroom)
    private String name;
    private Long roomNumber;
}
