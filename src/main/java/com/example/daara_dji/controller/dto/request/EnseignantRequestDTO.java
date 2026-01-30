package com.example.daara_dji.controller.dto.request;

import lombok.Data;

@Data
public class EnseignantRequestDTO {
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String telephone;
    private String specialite;
    private Long matierePrincipaleId;
}
