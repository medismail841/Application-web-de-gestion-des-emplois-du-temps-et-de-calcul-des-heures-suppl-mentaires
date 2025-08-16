package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Optional;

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

import com.Timetable.demo.Model.Annex1;
import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classyear;
import com.Timetable.demo.Model.Diploma;
import com.Timetable.demo.Repository.ClassgroupsRepository;
import com.Timetable.demo.Repository.ClassyearRepository;
import com.Timetable.demo.Repository.DiplomaRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class ClassyearController {
	
	 @Autowired
	    private ClassyearRepository classyearRepository;
	 @Autowired
	    private DiplomaRepository diplomaRepository;
	 @Autowired
	    private ClassgroupsRepository classgroupsRepository;
	    
	 // Get all teachers
	    @GetMapping("/classyears")
	    public List<Classyear> getAllclassyears() {
	        return classyearRepository.findAll();
	    }
	    
	    @GetMapping("/classyears+/{id}")
	    public ResponseEntity<Classyear> getClassyearWithAnnex1(@PathVariable Long id) {
	        Optional<Classyear> classyearOpt = classyearRepository.findByIdWithAnnex1(id);
	        if (classyearOpt.isPresent()) {
	            return ResponseEntity.ok(classyearOpt.get());
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
	 // Create teacher
	    @PostMapping("/classyears")
	    public Classyear createclassyear(@RequestBody Classyear classyear) {
	        if(classyear.getDiploma() != null && classyear.getDiploma().getId() != null) {
	            // Find the diploma by ID from the database
	            Diploma diploma = diplomaRepository.findById(classyear.getDiploma().getId()).orElse(null);
	            
	            if (diploma != null) {
	                // Set the diploma for the classyear
	                classyear.setDiploma(diploma);
	                
	                // Append the diploma name and diploma type to the class year name
	                String updatedClassyearName = classyear.getClassyearname() + " - " + diploma.getDiplomaname() + " - " + diploma.getDiplomaType() + "";
	                classyear.setClassyearname(updatedClassyearName);
	            }
	        }
	        return classyearRepository.save(classyear);
	    }

	    @GetMapping("/classyears/{id}")
	    public Classyear getClassyearById(@PathVariable Long id) {
	        return classyearRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFound("block not found with ID: " + id));
	    }
	    @PutMapping("/classyears/{id}")
	    public Classyear updateClassyear(@PathVariable Long id, @RequestBody Classyear updatedClassyear) {
	        return classyearRepository.findById(id)
	                .map(classyear -> {
	                    // Check if diploma ID is provided in the request
	                    if(updatedClassyear.getDiploma() != null && updatedClassyear.getDiploma().getId() != null) {
	                        // Find the diploma by ID from the database
	                        Diploma diploma = diplomaRepository.findById(updatedClassyear.getDiploma().getId()).orElse(null);
	                        // Set the diploma for the updated classyear
	                        classyear.setDiploma(diploma);
	                    }
	                    classyear.setClassyearname(updatedClassyear.getClassyearname());
	                    return classyearRepository.save(classyear);
	                })
	                .orElseThrow(() -> new ResourceNotFound("Classyear not found with ID: " + id));
	    }
	    
	    
	    @DeleteMapping("/classyears/{id}")
	    public ResponseEntity<?> deleteClassyears(@PathVariable Long id) {
	        Classyear classyear = classyearRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFound("Classyear not found with ID: " + id));

	        classyearRepository.delete(classyear);

	        return ResponseEntity.ok().build();
	    }   
	    @GetMapping("/classyears/{id}/groups")
	    public List<Classgroup> getAllClassgroupsForClassyear(@PathVariable Long id) {
	        // Retrieve the classgroups associated with the classyear ID
	        return classgroupsRepository.findByClassyearId(id);
	    }
	    
	    
	    
	    
	    @GetMapping("/classyears/by-diploma/{diplomaId}")
	    public List<Classyear> getClassYearsByDiploma(@PathVariable Long diplomaId) {
	        return classyearRepository.findByDiplomaId(diplomaId);
	    }
	    
	    @GetMapping("/annex/by-classyear/{id}")
	    public ResponseEntity<Annex1> getAnnexByClassyearId(@PathVariable Long id) {
	        Classyear cy = classyearRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Classyear not found"));

	        Annex1 annex = cy.getAnnex1(); // supposant qu'il y a un getAnnex()
	        return ResponseEntity.ok(annex);
	    }
}
