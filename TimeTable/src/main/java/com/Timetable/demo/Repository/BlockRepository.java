package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Timetable.demo.Model.Block;
import com.Timetable.demo.Model.Classroom;


public interface BlockRepository extends JpaRepository <Block , Long>{
	
	@Query("SELECT c FROM Classroom c WHERE c.block.id = :blockId")
    List<Classroom> findClassroomsByBlockId(Long blockId);

}
