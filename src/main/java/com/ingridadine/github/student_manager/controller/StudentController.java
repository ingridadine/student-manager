package com.ingridadine.github.student_manager.controller;

import com.ingridadine.github.student_manager.model.dto.StudentDTO;
import com.ingridadine.github.student_manager.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @Operation(
            summary = "Returns a list of students",
            description = "Returns a list of students",
            tags = {"Students"},
            operationId = "getAllStudents"
    )
    @GetMapping
    public List<StudentDTO> getAllStudents() {
        return studentService.getAllStudents();
    }
}
