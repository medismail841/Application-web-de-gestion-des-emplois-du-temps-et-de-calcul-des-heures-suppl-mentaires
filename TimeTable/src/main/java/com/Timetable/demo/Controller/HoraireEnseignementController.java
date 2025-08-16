package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Annex1;
import com.Timetable.demo.Model.Classyear;
import com.Timetable.demo.Model.Studyplan;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.SubjectSchedule;
import com.Timetable.demo.Repository.HoraireEnseignementRepository;
import com.Timetable.demo.Repository.SubjectRepository;

@RestController
@RequestMapping("/api/horaire-enseignement")
public class HoraireEnseignementController {
	  @Autowired
	    private SubjectRepository subjectRepository;
    @Autowired
    private HoraireEnseignementRepository horaireEnseignementRepository;
//    public void calculerVolumeHoraire(SubjectSchedule schedule) {
//        if (schedule == null || schedule.getClassyear() == null) return;
//
//        Classyear classyear = schedule.getClassyear();
//
//        if (classyear.getAnnex1() == null) return;
//
//        Annex1 annex1 = classyear.getAnnex1();
//
//        schedule.setVolumeHoraireCours(schedule.getDureeCours() * annex1.getNbrgrpCours());
//        schedule.setVolumeHoraireTd(schedule.getDureeTD() * annex1.getNbrgrpTd());
//        schedule.setVolumeHoraireTp(schedule.getDureeTP() * annex1.getNbrgrpTp());
//    }

  

    public void calculerVolumeHoraire(SubjectSchedule schedule) {
        // Étape 1 : Vérifier que l'objet schedule n'est pas vide
        if (schedule == null || schedule.getSubject() == null) return;

        Long subjectId = schedule.getSubject().getId();
        if (subjectId == null) return;

        // Étape 2 : Recharger le Subject complet à partir de son ID
        Subject subject = subjectRepository.findById(subjectId).orElse(null);
        if (subject == null) return;

        // Étape 3 : Naviguer vers annex1
        Studyplan studyplan = subject.getStudyplan();
        if (studyplan == null) return;

        Classyear classyear = studyplan.getClassyear();
        if (classyear == null) return;

        Annex1 annex = classyear.getAnnex1();
        if (annex == null) return;

        // Étape 4 : Calculer les volumes horaires
        int volumeCours = schedule.getDureeCours() * annex.getNbrgrpCours();
        int volumeTd = schedule.getDureeTD() * annex.getNbrgrpTd();
        int volumeTp = schedule.getDureeTP() * annex.getNbrgrpTp();

        // Étape 5 : Enregistrer les résultats
        schedule.setVolumeHoraireCours(volumeCours);
        schedule.setVolumeHoraireTd(volumeTd);
        schedule.setVolumeHoraireTp(volumeTp);
    }


    // Récupérer tous les horaires
    @GetMapping
    public List<SubjectSchedule> getAllHoraire() {
        return horaireEnseignementRepository.findAll();
    }

    @GetMapping("/bySubject/{subjectId}")
    public ResponseEntity<List<SubjectSchedule>> getHorairesBySubject(@PathVariable Long subjectId) {
        List<SubjectSchedule> horaires = horaireEnseignementRepository.findBySubjectId(subjectId);
        if (horaires.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(horaires);
        }
    }
    // Récupérer un horaire par id
    @GetMapping("/{id}")
    public ResponseEntity<SubjectSchedule> getHoraireById(@PathVariable Long id) {
        Optional<SubjectSchedule> horaire = horaireEnseignementRepository.findById(id);
        if (horaire.isPresent()) {
            return ResponseEntity.ok(horaire.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Ajouter un nouvel horaire
//    @PostMapping
//    public SubjectSchedule createHoraire(@RequestBody SubjectSchedule horaire) {
//        return horaireEnseignementRepository.save(horaire);
//    }
    @PostMapping
    public SubjectSchedule createHoraire(@RequestBody SubjectSchedule schedule) {
    	calculerVolumeHoraire(schedule); // appel ici
        return horaireEnseignementRepository.save(schedule);
    }


    // Mettre à jour un horaire existant
    @PutMapping("/{id}")
    public ResponseEntity<SubjectSchedule> updateHoraire(@PathVariable Long id, @RequestBody SubjectSchedule horaireDetails) {
        Optional<SubjectSchedule> optionalHoraire = horaireEnseignementRepository.findById(id);

        if (optionalHoraire.isPresent()) {
            SubjectSchedule horaire = optionalHoraire.get();
            horaire.setNbrSemaines(horaireDetails.getNbrSemaines());
            horaire.setSemestre(horaireDetails.getSemestre());
            horaire.setDureeTP(horaireDetails.getDureeTP());
            horaire.setDureeTD(horaireDetails.getDureeTD());
            horaire.setDureeCours(horaireDetails.getDureeCours());

            // 💡 Recalculer les volumes horaires ici
            calculerVolumeHoraire(horaire);
            
            SubjectSchedule updatedHoraire = horaireEnseignementRepository.save(horaire);
            return ResponseEntity.ok(updatedHoraire);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Supprimer un horaire par id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHoraire(@PathVariable Long id) {
        Optional<SubjectSchedule> horaire = horaireEnseignementRepository.findById(id);
        if (horaire.isPresent()) {
            horaireEnseignementRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
