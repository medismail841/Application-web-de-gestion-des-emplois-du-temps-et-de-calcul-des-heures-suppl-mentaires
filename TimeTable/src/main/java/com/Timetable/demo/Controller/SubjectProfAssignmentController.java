package com.Timetable.demo.Controller;

import com.Timetable.demo.Model.SubjectProfAssignment;
import com.Timetable.demo.Repository.SubjectProfAssignmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class SubjectProfAssignmentController {

    @Autowired
    private SubjectProfAssignmentRepository repository;

    // 📌 Ajouter une affectation
    @PostMapping
    public SubjectProfAssignment createAssignment(@RequestBody SubjectProfAssignment assignment) {
        return repository.save(assignment);
    }

    // 📌 Lister toutes les affectations
    @GetMapping
    public List<SubjectProfAssignment> getAllAssignments() {
        return repository.findAll();
    }

 

    // 📌 Affectations par enseignant
    @GetMapping("/teacher/{teacherId}")
    public List<SubjectProfAssignment> getAssignmentsByProf(@PathVariable Long teacherId) {
        return repository.findByProfId(teacherId);
    }
}
