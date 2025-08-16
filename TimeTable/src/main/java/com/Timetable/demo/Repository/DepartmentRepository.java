package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.Department;
import com.Timetable.demo.Model.Diploma;




public interface DepartmentRepository extends JpaRepository <Department , Long> {
	@Query("SELECT c FROM Diploma c WHERE c.department.id = :departmentid")
    List<Diploma> findDiplomasByDepartmentId(Long departmentid);
	//List<Department> findByInstitutId(Long institutId);

	List<Department> findByInstitutId(Long instId);


}
