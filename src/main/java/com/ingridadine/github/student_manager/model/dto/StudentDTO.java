package com.ingridadine.github.student_manager.model.dto;

import com.ingridadine.github.student_manager.model.entity.Student;

public record StudentDTO(Long id, String firstName,
                         String lastName,
                         String email,
                         String cpf,
                         String rg) {
    public static StudentDTO from(Student student) {
        return new StudentDTO(student.getId(), student.getFirstName(), student.getLastName(), student.getEmail(), student.getCpf(), student.getRg());
    }
}
