package com.ingridadine.github.student_manager.model.repository;

import com.ingridadine.github.student_manager.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
