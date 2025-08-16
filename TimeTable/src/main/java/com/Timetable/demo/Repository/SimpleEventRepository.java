package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.SimpleEvent;

@Repository
public interface SimpleEventRepository extends JpaRepository<SimpleEvent, Long> {

    // Méthode pour récupérer les événements par enseignant
    List<SimpleEvent> findByTeacher_Id(Long teacherId);  // Remplacer par Teacher_Id
    List<SimpleEvent> findByClassroom_Id(Long classroomId);

    // Méthode pour récupérer les événements par groupe de classe
    List<SimpleEvent> findByClassgroup_Id(Long classGroupId);  // Remplacer par Classgroup_Id

}
    
    
    /* 
 * 
 * 
 * 
    // Requête personnalisée : filtrer les événements selon le nom du professeur
    @Query("SELECT e FROM SimpleEvent e WHERE LOWER(e.teacher.firstName) = LOWER(?1)")
    List<SimpleEvent> findByTeacherFirstName(String teacherFirstName);*/
