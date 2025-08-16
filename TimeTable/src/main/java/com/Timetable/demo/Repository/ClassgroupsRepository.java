package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classyear;



public interface ClassgroupsRepository extends JpaRepository <Classgroup , Long> {
	List<Classgroup> findByClassyearId(Long classyearId);
	
	
	

}
