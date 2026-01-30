package com.example.daara_dji.controller.dto.reponse;


import lombok.Data;

@Data
public class StudentReponseDTO {
    private Long id;
    private String numEtudiant;
    private String nom;
    private String prenom;
    private String email;
    private String nomClasse;
}
