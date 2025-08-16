package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Timetable.demo.Model.Grade;
import com.Timetable.demo.Repository.GradeRepository;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin("*") // à adapter selon tes besoins
public class GradeController {

    @Autowired
    private GradeRepository gradeRepository;

    // Obtenir tous les grades
    @GetMapping
    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    // Obtenir un grade par ID
    @GetMapping("/{id}")
    public ResponseEntity<Grade> getGradeById(@PathVariable Long id) {
        Optional<Grade> grade = gradeRepository.findById(id);
        return grade.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Créer un nouveau grade
    @PostMapping
    public Grade createGrade(@RequestBody Grade grade) {
        return gradeRepository.save(grade);
    }

    // Modifier un grade existant
    @PutMapping("/{id}")
    public ResponseEntity<Grade> updateGrade(@PathVariable Long id, @RequestBody Grade updatedGrade) {
        return gradeRepository.findById(id).map(grade -> {
            grade.setGradeName(updatedGrade.getGradeName());
            grade.setHeuresRequises(updatedGrade.getHeuresRequises());
            grade.setLimiteHeuresSupplementaires(updatedGrade.getLimiteHeuresSupplementaires());
            grade.setTauxConversionTD(updatedGrade.getTauxConversionTD());
            grade.setTauxConversionTP(updatedGrade.getTauxConversionTP());
            grade.setTauxConversionCours(updatedGrade.getTauxConversionCours());
            return ResponseEntity.ok(gradeRepository.save(grade));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Supprimer un grade
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(@PathVariable Long id) {
        if (gradeRepository.existsById(id)) {
            gradeRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
