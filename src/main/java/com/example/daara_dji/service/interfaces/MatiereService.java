package com.example.daara_dji.service.interfaces;

import com.example.daara_dji.model.Matiere;
import java.util.List;

public interface MatiereService {
    Matiere saveMatiere(Matiere matiere);
    List<Matiere> getAllMatieres();
    Matiere getMatiereById(Long id);
    void deleteMatiere(Long id);
}
