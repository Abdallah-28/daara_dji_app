package com.example.daara_dji.service.implementation;

import com.example.daara_dji.model.Classe;
import com.example.daara_dji.model.Student;
import com.example.daara_dji.repository.ClasseRepository;
import com.example.daara_dji.repository.StudentRepository;
import com.example.daara_dji.service.interfaces.StudentService;
import lombok.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ClasseRepository classeRepository;


    @Override
    public Student createStudent(Student student, Long classeId) {
        String uniqueId = "ET-" + java.time.Year.now().getValue() + "-" +
                UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        student.setNumEtudiant(uniqueId);

        if(studentRepository.findByEmail(student.getEmail()).isPresent()){
            throw new RuntimeException("L'utilsateur avec ce meil existe deja");
        }

        //affecter a une classe
        if (classeId != null){
            Classe classe = classeRepository.findById(classeId)
                    .orElseThrow(() -> new RuntimeException("Aucune Classe avec trouvée avec l'ID " + classeId));

            student.setClasse(classe);
        }
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant non trouve avec l'id :" + id));
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);
        student.setNom(studentDetails.getNom());
        student.setPrenom(studentDetails.getPrenom());
        student.setEmail(studentDetails.getEmail());
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
