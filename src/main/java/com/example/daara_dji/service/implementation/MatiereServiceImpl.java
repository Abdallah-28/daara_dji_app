package com.example.daara_dji.service.implementation;

import com.example.daara_dji.model.Matiere;
import com.example.daara_dji.repository.MatiereRepository;
import com.example.daara_dji.service.interfaces.MatiereService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatiereServiceImpl implements MatiereService {
    private final MatiereRepository matiereRepository;

    @Override
    public Matiere saveMatiere(Matiere matiere) {
        return matiereRepository.save(matiere);
    }

    @Override
    public List<Matiere> getAllMatieres() {
        return matiereRepository.findAll();
    }

    @Override
    public Matiere getMatiereById(Long id) {
        return matiereRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matiere non trouvee avec l'ID : " + id));
    }

    @Override
    public void deleteMatiere(Long id) {
        matiereRepository.deleteById(id);
    }
}
