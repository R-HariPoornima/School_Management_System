package com.example.school_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class AddressResponse { //used to get address id,street,city,name
    private UUID id;
    private String street;
    private String city;
    private String state;
}
