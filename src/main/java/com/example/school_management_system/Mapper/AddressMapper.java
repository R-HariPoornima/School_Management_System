package com.example.school_management_system.Mapper;

import com.example.school_management_system.dto.AddressRequest;
import com.example.school_management_system.dto.AddressResponse;
import com.example.school_management_system.model.Address;

import java.util.Objects;

public class AddressMapper {

    public static AddressResponse toResponse(Address address) {
        if (Objects.isNull(address)) return null;

        return AddressResponse.builder()
                .id(address.getId())//we get id here it will be shown in the json response and also id is used for the update we get UUID path from the param in PUT request
                .street(address.getStreet())
                .city(address.getCity())
                .state(address.getState())
                .build();
    }

    public static Address toEntity(AddressRequest dto) {
        if (Objects.isNull(dto)) return null;

        return Address.builder()
                .street(dto.getStreet())
                .city(dto.getCity())
                .state(dto.getState())
                .build();
    }
}
