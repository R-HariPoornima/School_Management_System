package com.example.school_management_system.service;

import com.example.school_management_system.dto.AddressRequest;
import com.example.school_management_system.dto.AddressResponse;
import com.example.school_management_system.Mapper.AddressMapper;
import com.example.school_management_system.repository.AddressRepository;
import com.example.school_management_system.repository.StudentRepository;
import com.example.school_management_system.model.Address;
import com.example.school_management_system.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private StudentRepository studentRepository;

    public AddressResponse createAddress(UUID studentId, AddressRequest addressRequest) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Address address = AddressMapper.toEntity(addressRequest);
        address.setStudent(student);

        Address saved = addressRepository.save(address);
        return AddressMapper.toResponse(saved);
    }

    public AddressResponse getAddress(UUID id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));
        return AddressMapper.toResponse(address);
    }

    public List<AddressResponse> getAllAddresses() {
        List<Address> addresses = addressRepository.findAll();
        return addresses.stream()
                .map(AddressMapper::toResponse)
                .toList();
    }

    public AddressResponse updateAddress(UUID id, AddressRequest updatedData) {
        Address existingAddress = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        existingAddress.setStreet(updatedData.getStreet());
        existingAddress.setCity(updatedData.getCity());
        existingAddress.setState(updatedData.getState());

        return AddressMapper.toResponse(addressRepository.save(existingAddress));
    }

    public void deleteAddress(UUID id) {
        addressRepository.deleteById(id);
    }

    public Page<AddressResponse> getAddressesPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return addressRepository.findAll(pageable)
                .map(AddressMapper::toResponse);
    }
}
