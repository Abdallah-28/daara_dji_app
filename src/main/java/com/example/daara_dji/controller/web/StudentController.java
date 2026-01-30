package com.example.daara_dji.controller.web;


import com.example.daara_dji.controller.dto.reponse.StudentReponseDTO;
import com.example.daara_dji.controller.dto.request.StudentRequestDTO;
import com.example.daara_dji.mapper.StudentMapper;
import com.example.daara_dji.model.Student;
import com.example.daara_dji.service.interfaces.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Gestion Etudiants", description = "Endpoints pour gerer les etudiants de DAARA DJI")
public class StudentController {
    private final StudentService studentService;
    private final StudentMapper studentMapper;

    @PostMapping
    @Operation(summary = "Creer un nouvel etudiant")
    public ResponseEntity<StudentReponseDTO> create(@RequestBody StudentRequestDTO requestDTO){
        Student student = studentMapper.toEntity(requestDTO);
        Student createdStudent = studentService.createStudent(student, requestDTO.getClasseId());
        return new ResponseEntity<>(studentMapper.toReponseDTO(createdStudent), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Lister tous les etudiants")
    public ResponseEntity<List<StudentReponseDTO>> getAll(){
        List<StudentReponseDTO> students = studentService.getAllStudents()
                .stream()
                .map(studentMapper::toReponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recuperer un etudiant par son ID")
    public ResponseEntity<StudentReponseDTO> getById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(studentMapper.toReponseDTO(student));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un etudiant")
    public ResponseEntity<StudentReponseDTO> update(@PathVariable Long id, @RequestBody StudentRequestDTO requestDTO) {
        Student studentDetails = studentMapper.toEntity(requestDTO);
        Student updatedStudent = studentService.updateStudent(id, studentDetails);
        return ResponseEntity.ok(studentMapper.toReponseDTO(updatedStudent));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un etudiant")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
