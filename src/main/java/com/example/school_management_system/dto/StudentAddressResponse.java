package com.example.school_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentAddressResponse { //used to get name and address associated with student used in getStudentsByCity(CB)
    private String name;
    private AddressResponse address;

}
