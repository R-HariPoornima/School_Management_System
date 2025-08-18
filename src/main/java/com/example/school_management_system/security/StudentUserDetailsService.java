package com.example.school_management_system.security;

import com.example.school_management_system.model.Student;
import com.example.school_management_system.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentUserDetailsService implements UserDetailsService {//

    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
Student student = studentRepository.findByUsername(username)
        .orElseThrow(() ->new UsernameNotFoundException("student not found with username"+username));

return  User.builder()//converts student entity to spring security userdetails object
        .username(student.getUsername())
        .password(student.getPassword())
        .roles("STUDENT")
        .build();

    }

}
