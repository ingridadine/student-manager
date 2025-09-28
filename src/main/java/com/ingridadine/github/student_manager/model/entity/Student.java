package com.ingridadine.github.student_manager.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String cpf;
    private String rg;
}
