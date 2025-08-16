package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Timetable.demo.Model.Teacher;

@Repository
public interface TeacherRepository extends JpaRepository <Teacher , Long> {

	List<Teacher> findByFirstName(String name);
	@Query("SELECT t FROM Teacher t WHERE t.role = 'Department head' AND t.departmentName = :departmentName")
    Teacher findDepartmentHeadByDepartmentName(String departmentName);
	

}
