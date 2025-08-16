package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Department;
import com.Timetable.demo.Model.Diploma;

public interface DiplomaRepository extends JpaRepository <Diploma , Long> {
	
	List<Diploma> findByDepartmentId(Long departmentId);

}
