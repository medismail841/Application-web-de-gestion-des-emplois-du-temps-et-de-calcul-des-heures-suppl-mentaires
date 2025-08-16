package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.Studyplan;

@Repository
public interface StudyplanRepository extends JpaRepository<Studyplan, Long> {
	
	
    List<Studyplan> findByClassyear_Diploma_Id(Long diplomaId);
    List<Studyplan> findByClassyearId(Long classyearId);

}
