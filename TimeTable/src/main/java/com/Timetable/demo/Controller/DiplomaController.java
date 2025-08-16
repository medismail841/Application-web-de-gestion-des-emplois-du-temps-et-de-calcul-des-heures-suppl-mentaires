package com.Timetable.demo.Controller;

import java.util.List;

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

import com.Timetable.demo.Model.Diploma;
import com.Timetable.demo.Model.Block;
import com.Timetable.demo.Model.Department; // Import Department model
import com.Timetable.demo.Repository.DiplomaRepository;
import com.Timetable.demo.exception.ResourceNotFound;
import com.Timetable.demo.Repository.DepartmentRepository; // Import Department repository

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class DiplomaController {
    
    @Autowired
    private DiplomaRepository diplomaRepository;
    
    @Autowired // Autowire DepartmentRepository
    private DepartmentRepository departmentRepository;
    
    // Get all diplomas with their associated departments
    @GetMapping("/diplomas")
    public List<Diploma> getAllDiplomas() {
        return diplomaRepository.findAll();
    }
    
    // Create diploma with associated department
    @PostMapping("/diplomas")
    public Diploma createDiploma(@RequestBody Diploma diploma) {
        // Check if department ID is provided in the request
        if(diploma.getDepartment() != null && diploma.getDepartment().getId() != null) {
            // Find the department by ID from the database
            Department department = departmentRepository.findById(diploma.getDepartment().getId()).orElse(null);
            // Set the department for the diploma
            diploma.setDepartment(department);
        }
        return diplomaRepository.save(diploma);
    }
    @GetMapping("/diplomas/{id}")
    public Diploma getDiplomasById(@PathVariable Long id) {
        return diplomaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("diploma not found with ID: " + id));
    }
    @PutMapping("/diplomas/{id}")
    public Diploma updateDiploma(@PathVariable Long id, @RequestBody Diploma updatedDiploma) {
        return diplomaRepository.findById(id)
                .map(diploma -> {
                    // Check if department ID is provided in the request
                    if(updatedDiploma.getDepartment() != null && updatedDiploma.getDepartment().getId() != null) {
                        // Find the department by ID from the database
                        Department department = departmentRepository.findById(updatedDiploma.getDepartment().getId()).orElse(null);
                        // Set the department for the updated diploma
                        diploma.setDepartment(department);
                    }
                    diploma.setDiplomaname(updatedDiploma.getDiplomaname());
                    diploma.setDiplomaType(updatedDiploma.getDiplomaType());
                    return diplomaRepository.save(diploma);
                })
                .orElseThrow(() -> new ResourceNotFound("Diploma not found with ID: " + id));
    }
    @DeleteMapping("/diplomas/{id}")
    public ResponseEntity<?> deleteDiploma(@PathVariable Long id) {
        return diplomaRepository.findById(id)
                .map(diploma -> {
                    diplomaRepository.delete(diploma);
                    return ResponseEntity.ok().build();
                })
                .orElseThrow(() -> new ResourceNotFound("Diploma not found with ID: " + id));
    }
    
    
    
    @GetMapping("/diplomas/by-department/{deptId}")
    public List<Diploma> getDiplomasByDepartment(@PathVariable Long deptId) {
        return diplomaRepository.findByDepartmentId(deptId);
    }
    
}
