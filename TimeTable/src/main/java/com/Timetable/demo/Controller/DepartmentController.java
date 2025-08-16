package com.Timetable.demo.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Department;
import com.Timetable.demo.Model.Diploma;
import com.Timetable.demo.Repository.DepartmentRepository;
import com.Timetable.demo.Repository.DiplomaRepository;
import com.Timetable.demo.Repository.InstitutRepository;
import com.Timetable.demo.exception.ResourceNotFound;


@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class DepartmentController {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DiplomaRepository diplomaRepository;
    @Autowired
    private InstitutRepository institutRepository;
 // Get all teachers
    @GetMapping("/departments")
    public List<Department> getAlldepartments() {
        return departmentRepository.findAll();
    }
 // Create teacher
    @PostMapping("/departments")
    public Department createdepartments(@RequestBody Department department) {
        return departmentRepository.save(department);
    }
    @GetMapping("/departments/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("department not found with ID: " + id));
    }
    @PutMapping("/departments/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id, @RequestBody Department departmentDetails) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Department not found with id: " + id));

        department.setDepartmentname(departmentDetails.getDepartmentname());

        // Mettre à jour l'institut associé
        department.setInstitut(departmentDetails.getInstitut());

        Department updatedDepartment = departmentRepository.save(department);
        return ResponseEntity.ok(updatedDepartment);
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteDepartment(@PathVariable Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Department not found with id: " + id));

        departmentRepository.delete(department);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/departments/{id}/diplomas")
    public List<Diploma> getAllDiplomasForDepartment(@PathVariable Long id) {
        // Retrieve the diplomas associated with the department ID
        return diplomaRepository.findByDepartmentId(id);
    }
    
   
    @GetMapping("/department/by-institut/{instId}")
    public List<Department> getDepartmentsByInstitut(@PathVariable Long instId) {
        return departmentRepository.findByInstitutId(instId);
    }
    
}
