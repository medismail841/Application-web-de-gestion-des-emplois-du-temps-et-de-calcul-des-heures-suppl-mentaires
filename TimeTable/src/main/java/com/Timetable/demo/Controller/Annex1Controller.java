package com.Timetable.demo.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Timetable.demo.Model.Annex1;
import com.Timetable.demo.Model.Classyear;
import com.Timetable.demo.Repository.Annex1Repository;
import com.Timetable.demo.Repository.ClassyearRepository;

@RestController
@RequestMapping("/api/annex1")
public class Annex1Controller {

    @Autowired
    private Annex1Repository annex1Repository;

    @Autowired
    private ClassyearRepository classyearRepository;

    // 🔹 Liste de tous les Annex1
    @GetMapping
    public ResponseEntity<?> getAllAnnex1() {
        return ResponseEntity.ok(annex1Repository.findAll());
    }

    // Méthode privée pour calculer les capacités automatiquement
    private void calculerCapacites(Annex1 annex1) {
        int nbrGrpCours = annex1.getNbrgrpCours() > 0 ? annex1.getNbrgrpCours() : 1;
        int nbrGrpTd = annex1.getNbrgrpTd() > 0 ? annex1.getNbrgrpTd() : 1;
        int nbrGrpTp = annex1.getNbrgrpTp() > 0 ? annex1.getNbrgrpTp() : 1;

        int nombreEtudiants = annex1.getNombreEtudiants();

        annex1.setCapaciteCours(nombreEtudiants / nbrGrpCours);
        annex1.setCapaciteTd(nombreEtudiants / nbrGrpTd);
        annex1.setCapaciteTp(nombreEtudiants / nbrGrpTp);
    }

    // 🔹 Ajouter un Annex1 pour une Classyear existante
    @PostMapping("/add/{classyearId}")
    public ResponseEntity<?> createAnnex1(@PathVariable Long classyearId, @RequestBody Annex1 annex1) {
        System.out.println("CreateAnnex1 called with classyearId=" + classyearId);
        Optional<Classyear> optionalClassyear = classyearRepository.findById(classyearId);

        if (!optionalClassyear.isPresent()) {
            System.out.println("Classyear not found!");
            return ResponseEntity.badRequest().body("Classyear introuvable");
        }

        Classyear classyear = optionalClassyear.get();
        annex1.setClassyear(classyear);

        calculerCapacites(annex1);
        System.out.println("Calculated capacities: " + annex1.getCapaciteCours());

        Annex1 savedAnnex1 = annex1Repository.save(annex1);
        System.out.println("Saved annex1 with id: " + savedAnnex1.getId());

        classyear.setAnnex1(savedAnnex1);
        classyearRepository.save(classyear);

        return ResponseEntity.ok(savedAnnex1);
    }


    // 🔹 Récupérer un Annex1 par ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getAnnex1ById(@PathVariable Long id) {
        Optional<Annex1> annex1 = annex1Repository.findById(id);
        return annex1.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 🔹 Modifier un Annex1
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAnnex1(@PathVariable Long id, @RequestBody Annex1 updatedAnnex1) {
        Optional<Annex1> optionalAnnex1 = annex1Repository.findById(id);

        if (!optionalAnnex1.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Annex1 annex1 = optionalAnnex1.get();

        // Mise à jour des champs modifiables
        annex1.setNombreEtudiants(updatedAnnex1.getNombreEtudiants());
        annex1.setNbrgrpCours(updatedAnnex1.getNbrgrpCours());
        annex1.setNbrgrpTd(updatedAnnex1.getNbrgrpTd());
        annex1.setNbrgrpTp(updatedAnnex1.getNbrgrpTp());

        // Recalcule automatique des capacités
        calculerCapacites(annex1);

        annex1Repository.save(annex1);

        return ResponseEntity.ok(annex1);
    }

    // 🔹 Supprimer un Annex1
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAnnex1(@PathVariable Long id) {
        Optional<Annex1> optionalAnnex1 = annex1Repository.findById(id);
        
        if (!optionalAnnex1.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Annex1 annex1 = optionalAnnex1.get();

        // ⚠️ Libérer la relation dans Classyear
        Classyear classyear = annex1.getClassyear();
        if (classyear != null) {
            classyear.setAnnex1(null);
            classyearRepository.save(classyear);
        }

        // ✅ Ensuite supprimer
        annex1Repository.deleteById(id);
        return ResponseEntity.noContent().build(); // renvoie 204 No Content

        //return ResponseEntity.ok().body("Annex1 supprimé avec succès.");-->string fel fct front mch void
    }

}
