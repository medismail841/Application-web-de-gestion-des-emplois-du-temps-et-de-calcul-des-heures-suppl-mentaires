package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Timetable.demo.Model.Classroom;


public interface ClassroomRepository extends JpaRepository <Classroom , Long>{
	List<Classroom> findByType(String type);
	List<Classroom> findByTypeIn(List<String> types);
	@Query("SELECT c FROM Classroom c JOIN c.subjects s WHERE s.id = :subjectId")
    List<Classroom> findBySubjectId(@Param("subjectId") Long subjectId);
    Classroom findByClassname(String classname); // ← méthode personnalisée ici
	

}
