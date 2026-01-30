package com.example.daara_dji.mapper;

import com.example.daara_dji.controller.dto.reponse.ClasseResponseDTO;
import com.example.daara_dji.model.Classe;
import com.example.daara_dji.model.Matiere;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ClasseMapper {
    public ClasseResponseDTO toResponseDTO(Classe classe) {
        ClasseResponseDTO dto = new ClasseResponseDTO();
        dto.setId(classe.getId());
        dto.setNom(classe.getNom());
        dto.setNiveau(classe.getNiveau());
        dto.setNbreEtudiants(classe.getStudents() != null ? classe.getStudents().size() : 0);
        if (classe.getMatieres() != null) {
            dto.setNomsMatieres(classe.getMatieres().stream()
                    .map(Matiere::getNom)
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    public Classe toEntity(ClasseResponseDTO dto) {
        return Classe.builder()
                .nom(dto.getNom())
                .niveau(dto.getNiveau())
                .build();
    }
}
