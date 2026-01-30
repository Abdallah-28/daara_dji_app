package com.example.daara_dji.controller.dto.reponse;

import lombok.Data;

import java.util.List;

@Data
public class ClasseResponseDTO {
    private Long id;
    private String nom;
    private String niveau;
    private int nbreEtudiants;
    private List<String> nomsMatieres;
}
