package com.Timetable.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.Grade;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
    // Tu peux ajouter ici des méthodes personnalisées si nécessaire, par exemple :
    // List<Grade> findByGradeName(String gradeName);
}
