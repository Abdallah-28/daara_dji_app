package com.example.daara_dji.controller.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentRequestDTO {
    private String nom;
    private String prenom;
    private String email;
    private LocalDate dateNaissance;
    private String adresse;
    private String tel;
    private String nomTuteur;
    private String telTuteur;
    private Long classeId;
}
