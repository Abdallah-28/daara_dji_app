package com.example.daara_dji.controller.dto.request;

import lombok.Data;

@Data
public class NoteRequestDTO {
    private Long studentId;
    private Long matiereId;
    private Long enseignantId;
    private Double valeur;
    private String type;
}
