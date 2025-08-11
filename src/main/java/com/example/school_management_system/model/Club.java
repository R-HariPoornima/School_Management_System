package com.example.school_management_system.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Club {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "club_name")
    private String clubName;


    @ManyToMany(mappedBy = "clubs")
    @JsonBackReference
    private Set<Student> students = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Club)) return false;
        Club club = (Club) o;
        return id != null && id.equals(club.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
