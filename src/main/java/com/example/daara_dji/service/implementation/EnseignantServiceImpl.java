package com.example.daara_dji.service.implementation;

import com.example.daara_dji.model.Classe;
import com.example.daara_dji.model.Enseignant;
import com.example.daara_dji.model.Role;
import com.example.daara_dji.model.User;
import com.example.daara_dji.repository.ClasseRepository;
import com.example.daara_dji.repository.EnseignantRepository;
import com.example.daara_dji.service.interfaces.EnseignantService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnseignantServiceImpl implements EnseignantService {
    private final EnseignantRepository enseignantRepository;
    private final ClasseRepository classeRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public Enseignant createEnseignant(Enseignant enseignant, String password) {
        //Preparer le compte User
        User user = enseignant.getUser();
        user.setPassword(passwordEncoder.encode(password));
        user.setRoles(Collections.singleton(Role.TEACHER)); //Verifie qu'il a le bon role

        return enseignantRepository.save(enseignant);
    }

    @Override
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }

    @Override
    public Enseignant getEnseignantById(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));
    }

    @Override
    public Enseignant getEnseignantByEmail(String email) {
        return enseignantRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable pour l'email : " + email));
    }

    public List<Classe> getClassesDeLenseignant(Long enseignantId) {
        Enseignant enseignant = getEnseignantById(enseignantId);
        return enseignant.getClasses();
    }

    @Override
    @Transactional
    public void assignerClasseAEnseignant(Long enseignantId, Long classeId) {
        Enseignant enseignant = getEnseignantById(enseignantId);
        Classe classe = classeRepository.findById(classeId)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));

        if (!enseignant.getClasses().contains(classe)) {
            enseignant.getClasses().add(classe);
            enseignantRepository.save(enseignant);
        }
    }



    @Override
    public void deleteEnseignant(Long id) {
        enseignantRepository.deleteById(id);
    }
}
