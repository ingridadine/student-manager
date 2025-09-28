package com.ingridadine.github.student_manager.service;

import com.ingridadine.github.student_manager.model.dto.StudentDTO;
import com.ingridadine.github.student_manager.model.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(StudentDTO::from).toList();
    }
}
