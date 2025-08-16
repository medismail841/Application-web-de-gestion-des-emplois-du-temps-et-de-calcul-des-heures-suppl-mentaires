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
import com.Timetable.demo.Model.Institut;
import com.Timetable.demo.Repository.DepartmentRepository;
import com.Timetable.demo.Repository.InstitutRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class InstitutController {

    @Autowired
    private InstitutRepository institutRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // Get all instituts
    @GetMapping("/instituts")
    public List<Institut> getAllInstituts() {
        return institutRepository.findAll();
    }

    // Create institut
    @PostMapping("/instituts")
    public Institut addInstitut(@RequestBody Institut institut) {
        return institutRepository.save(institut);
    }

    // Get institut by ID
    @GetMapping("/instituts/{id}")
    public Institut getInstitutById(@PathVariable Long id) {
        return institutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Institut not found with ID: " + id));
    }

    // Update institut
    @PutMapping("/instituts/{id}")
    public ResponseEntity<Institut> updateInstitut(@PathVariable Long id, @RequestBody Institut institutDetails) {
        Institut institut = institutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Institut not found with ID: " + id));

        institut.setInstitutName(institutDetails.getInstitutName());

        Institut updatedInstitut = institutRepository.save(institut);
        return ResponseEntity.ok(updatedInstitut);
    }

    // Delete institut
    @DeleteMapping("/instituts/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteInstitut(@PathVariable Long id) {
        Institut institut = institutRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Institut not found with ID: " + id));

        institutRepository.delete(institut);
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }

    // Get departments by institut ID
  /*  @GetMapping("/instituts/{id}/departments")
    public List<Department> getAllDepartmentsForInstitut(@PathVariable Long id) {
        return departmentRepository.findByInstitutId(id);
    }*/
}
