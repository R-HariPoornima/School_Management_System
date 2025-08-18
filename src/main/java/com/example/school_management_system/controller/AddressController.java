package com.example.school_management_system.controller;

import com.example.school_management_system.dto.AddressRequest;
import com.example.school_management_system.dto.AddressResponse;
import com.example.school_management_system.repository.AddressRepository;
import com.example.school_management_system.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    private AddressService addressService;
    @Autowired
    private AddressRepository addressRepository;

    @PostMapping("/student/{studentId}")//address posting to a particular student
    public ResponseEntity<AddressResponse> addAddress(
            @PathVariable UUID studentId,
            @RequestBody AddressRequest addressRequest) {
        AddressResponse savedAddress = addressService.createAddress(studentId, addressRequest);
        return ResponseEntity.ok(savedAddress);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponse> getAddress(@PathVariable UUID id) {
        AddressResponse address = addressService.getAddress(id);
        return ResponseEntity.ok(address);
    }

    @GetMapping("/all")
    public ResponseEntity<List<AddressResponse>> getAllAddresses() {
        List<AddressResponse> addressList = addressService.getAllAddresses();
        return ResponseEntity.ok(addressList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable UUID id,
            @RequestBody AddressRequest updatedAddress) {
        AddressResponse updated = addressService.updateAddress(id, updatedAddress);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable UUID id) {
        addressService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/paginatedAddress")
    public ResponseEntity<Page<AddressResponse>> getAllAddressesPaginated(
            @RequestParam int page,
            @RequestParam int size) {
        Page<AddressResponse> ap = addressService.getAddressesPage(page, size);
        return ResponseEntity.ok(ap);
    }
}
