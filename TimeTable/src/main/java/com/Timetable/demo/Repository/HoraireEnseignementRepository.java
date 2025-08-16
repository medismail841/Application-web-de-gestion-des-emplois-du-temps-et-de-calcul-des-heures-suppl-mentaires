package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.SubjectSchedule;

@Repository
public interface HoraireEnseignementRepository extends JpaRepository<SubjectSchedule, Long> {

    // Recherche par Subject ID (utile pour récupérer l'horaire d'une matière spécifique)
    //Optional<HoraireEnseignement> findBySubjectId(Long subjectId);
    List<SubjectSchedule> findBySubjectId(Long subjectId);

}
