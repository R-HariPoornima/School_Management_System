package com.example.school_management_system.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {//used to get the student name,id,address,club names
    private UUID id;
    @JsonProperty("Name of The Student")
    private String name;
    private AddressResponse address;
    private ClassroomSimpleResponse classroom;
    private Set<String> clubNames;

}
