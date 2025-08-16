package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.SubjectProfAssignment;

public interface SubjectProfAssignmentRepository extends JpaRepository<SubjectProfAssignment, Long> {
	//List<SubjectProfAssignment> findBySubject_Id(Long subjectId);
	    List<SubjectProfAssignment> findByProfId(Long profId);

		

}

