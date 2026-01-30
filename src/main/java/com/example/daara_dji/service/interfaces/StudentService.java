package com.example.daara_dji.service.interfaces;

import com.example.daara_dji.model.Student;
import java.util.List;


public interface StudentService {
    Student createStudent(Student student, Long classeId);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    void deleteStudent(Long id);
}
