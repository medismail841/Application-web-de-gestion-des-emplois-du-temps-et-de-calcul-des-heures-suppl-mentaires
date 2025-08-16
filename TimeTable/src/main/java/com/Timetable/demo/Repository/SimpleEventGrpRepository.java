package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.SimpleEventGrp;
import com.Timetable.demo.Model.Subject;

@Repository
public interface SimpleEventGrpRepository extends JpaRepository<SimpleEventGrp, Long> {

	List<SimpleEventGrp> findByClassgroup_Id(Long groupId);//affichage des events de grp 
	
	List<SimpleEventGrp> findByTeacher_Id(Long teacherId);//pour le controle 
List<SimpleEventGrp> findByClassroom_Id(Long classroomId);//pour le controle 
List<SimpleEventGrp> findBySubject_Id(Long subjectId);
List<SimpleEventGrp> findBySubject_IdAndClassgroup_Id(Long subjectId, Long groupId);

}
