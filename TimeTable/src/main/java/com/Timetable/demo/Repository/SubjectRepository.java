package com.Timetable.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Timetable.demo.Model.Subject;

public interface SubjectRepository extends JpaRepository <Subject , Long> {
	
	Subject findBySubjectName(String subjectName);
	
	
	@Query("SELECT s FROM Subject s JOIN FETCH s.studyplan")
    List<Subject> findAllWithStudyplan();
	
//	@Query("SELECT s FROM Subject s WHERE s.studyplan.id = :studyplanId")
//    List<Subject> findByStudyplanId(@Param("studyplanId") Long studyplanId);
	
    List<Subject> findByStudyplanId(Long studyplanId);

	
    @Query("SELECT s FROM Subject s " +
            "JOIN s.studyplan sp " +
            "JOIN sp.classyear cy " +
            "JOIN cy.diploma d " +
            "WHERE d.id = :diplomaId")
     List<Subject> findSubjectsByDiplomaId(Long diplomaId);
    
    
    
    @Query("SELECT s FROM Subject s " +
    	       "JOIN s.studyplan sp " +
    	       "JOIN sp.classyear cy " +
    	       "WHERE cy.id = :classyearId")
    	List<Subject> findSubjectsByClassyearId(@Param("classyearId") Long classyearId);
    
    
    
    @Query("""
    		  SELECT s FROM Subject s
    		  LEFT JOIN FETCH s.studyplan sp
    		  LEFT JOIN FETCH sp.classyear cy
    		  LEFT JOIN FETCH cy.annex1 a
    		  WHERE s.id = :id
    		""")
    		Optional<Subject> findByIdWithAllRelations(@Param("id") Long id);

    
    
}
