package com.example.daara_dji.mapper;

import com.example.daara_dji.controller.dto.request.MatiereRequestDTO;
import com.example.daara_dji.model.Matiere;

public class MatiereMapper {
    public Matiere toEntity(MatiereRequestDTO dto) {
        return Matiere.builder()
                .nom(dto.getNom())
                .coef(dto.getCoef())
                .description(dto.getDescription())
                .build();
    }
}
