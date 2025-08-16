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

import com.Timetable.demo.Model.Block;
import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classyear; // Import Classyear
import com.Timetable.demo.Repository.ClassgroupsRepository;
import com.Timetable.demo.Repository.ClassyearRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class ClassgroupsController {
    
    @Autowired
    private ClassgroupsRepository classgroupsRepository;
    
    @Autowired
    private ClassyearRepository classyearRepository;
    
    // Get all class groups
    @GetMapping("/groups")
    public List<Classgroup> getAllClassGroups() {
        return classgroupsRepository.findAll();
    }
    
    // Create class group
    @PostMapping("/groups")
    public Classgroup createClassGroup(@RequestBody Classgroup classgroup) {
        if (classgroup.getClassyear() != null && classgroup.getClassyear().getId() != null) {
            // Find the class year by ID from the database
            Classyear classyear = classyearRepository.findById(classgroup.getClassyear().getId()).orElse(null);
            // Set the class year for the class group
            classgroup.setClassyear(classyear);
        }
        return classgroupsRepository.save(classgroup);
    }
    @GetMapping("/groups/{id}")
    public Classgroup getClassgroupById(@PathVariable Long id) {
        return classgroupsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Classgroup not found with ID: " + id));
    }
    @PutMapping("/groups/{id}")
    public Classgroup updateClassGroup(@PathVariable Long id, @RequestBody Classgroup updatedClassGroup) {
        return classgroupsRepository.findById(id)
                .map(classGroup -> {
                    // Check if class year ID is provided in the request
                    if(updatedClassGroup.getClassyear() != null && updatedClassGroup.getClassyear().getId() != null) {
                        // Find the class year by ID from the database
                        Classyear classyear = classyearRepository.findById(updatedClassGroup.getClassyear().getId()).orElse(null);
                        // Set the class year for the updated class group
                        classGroup.setClassyear(classyear);
                    }
                    classGroup.setGroupname(updatedClassGroup.getGroupname());
                    return classgroupsRepository.save(classGroup);
                })
                .orElseThrow(() -> new ResourceNotFound("Class group not found with ID: " + id));
    }
    @DeleteMapping("/groups/{id}")
    public ResponseEntity<?> deleteClassGroup(@PathVariable Long id) {
        return classgroupsRepository.findById(id)
                .map(classGroup -> {
                    classgroupsRepository.delete(classGroup);
                    return ResponseEntity.ok().build();
                })
                .orElseThrow(() -> new ResourceNotFound("Class group not found with ID: " + id));
    }
    
}
