package com.Timetable.demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Timetable.demo.Model.Classyear;


public interface ClassyearRepository extends JpaRepository <Classyear , Long> {
	

	List<Classyear> findByDiplomaId(Long diplomaId);
	
	@Query("SELECT c FROM Classyear c LEFT JOIN FETCH c.annex1 WHERE c.id = :id")
	Optional<Classyear> findByIdWithAnnex1(@Param("id") Long id);

	 
}
