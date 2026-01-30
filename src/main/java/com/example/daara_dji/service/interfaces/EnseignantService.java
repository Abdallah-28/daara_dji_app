package com.example.daara_dji.service.interfaces;

import com.example.daara_dji.model.Enseignant;

import java.util.List;

public interface EnseignantService {
    Enseignant createEnseignant(Enseignant enseignant, String password);
    List<Enseignant> getAllEnseignants();
    Enseignant getEnseignantById(Long id);
    Enseignant getEnseignantByEmail(String email);
    void assignerClasseAEnseignant(Long enseignantId, Long classeId);
    void deleteEnseignant(Long id);
}
