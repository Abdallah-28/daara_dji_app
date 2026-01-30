package com.example.daara_dji.mapper;

import com.example.daara_dji.controller.dto.reponse.StudentReponseDTO;
import com.example.daara_dji.controller.dto.request.StudentRequestDTO;
import com.example.daara_dji.model.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDTO dto){
        return Student.builder()
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .email(dto.getEmail())
                .dateNaissance(dto.getDateNaissance())
                .adresse(dto.getAdresse())
                .tel(dto.getTel())
                .nomTuteur(dto.getNomTuteur())
                .telTuteur(dto.getTelTuteur())
                .build();
    }

    public StudentReponseDTO toReponseDTO(Student student){
        StudentReponseDTO dto = new StudentReponseDTO();
        dto.setId(student.getId());
        dto.setNumEtudiant(student.getNumEtudiant());
        dto.setNom(student.getNom());
        dto.setPrenom(student.getPrenom());
        dto.setEmail(student.getEmail());
        if (student.getClasse() != null) {
            dto.setNomClasse(student.getClasse().getNom());
        }else {
            // Log pour debugger si c'est null au niveau de l'entité
            System.out.println("Attention : L'objet Classe est null pour l'étudiant " + student.getNom());
        }

        return dto;
    }
}
