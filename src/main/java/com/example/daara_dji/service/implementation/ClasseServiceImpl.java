package com.example.daara_dji.service.implementation;

import com.example.daara_dji.model.Classe;
import com.example.daara_dji.model.Matiere;
import com.example.daara_dji.repository.ClasseRepository;
import com.example.daara_dji.repository.MatiereRepository;
import com.example.daara_dji.service.interfaces.ClasseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClasseServiceImpl implements ClasseService {

    private final ClasseRepository classeRepository;
    private final MatiereRepository matiereRepository;

    @Override
    public Classe createClasse(Classe classe) {
        return classeRepository.save(classe);
    }

    @Override
    public List<Classe> getAllClasse() {
        return classeRepository.findAll();
    }

    @Override
    public Classe getClasseById(Long id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aucune classe trouvee avec Cette ID : " + id));
    }

    @Override
    public void deleteClasse(Long id) {
        classeRepository.deleteById(id);
    }

    //Pour lier une matiere a une classe
    @Override
    public void ajouterMatiereClasse(Long classeId, Long matiereId){
        Classe classe = classeRepository.findById(classeId)
                .orElseThrow(() -> new RuntimeException("Classe non trouvée"));
        Matiere matiere = matiereRepository.findById(matiereId)
                .orElseThrow(() -> new RuntimeException("Matière non trouvée"));

        if (!classe.getMatieres().contains(matiere)) {
            classe.getMatieres().add(matiere);
            classeRepository.save(classe);
        }
    }
}
