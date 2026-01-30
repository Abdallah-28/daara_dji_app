package com.example.daara_dji.service.interfaces;

import com.example.daara_dji.model.Classe;

import java.util.List;

public interface ClasseService {
    Classe createClasse(Classe classe);
    List<Classe> getAllClasse();
    Classe getClasseById(Long id);
    void deleteClasse(Long id);
    public void ajouterMatiereClasse(Long classeId, Long matiereId);
}
