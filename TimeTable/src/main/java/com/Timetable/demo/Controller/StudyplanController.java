package com.Timetable.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
import com.Timetable.demo.Model.Studyplan;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Repository.StudyplanRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class StudyplanController {
	
	@Autowired
    private StudyplanRepository studyplanRepository;
	
		
	  // ➕ Récupérer tous les plans d'études par diplôme
    @GetMapping("/studyplans/bydiploma/{diplomaId}")
    public ResponseEntity<List<Studyplan>> getStudyplansByDiploma(@PathVariable Long diplomaId) {
        List<Studyplan> studyplans = studyplanRepository.findByClassyear_Diploma_Id(diplomaId);
        return ResponseEntity.ok(studyplans);
    }
	@GetMapping("/studyplans")
    public ResponseEntity<List<Studyplan>> getAllStudyplans() {
        List<Studyplan> studyplans = studyplanRepository.findAll();
        return ResponseEntity.ok(studyplans);
    }
	@PostMapping("/studyplans")
	public ResponseEntity<Studyplan> createStudyplan(@RequestBody Studyplan studyplanDTO) {
	    Studyplan studyplan = new Studyplan(studyplanDTO.getStudyplanname(), studyplanDTO.getClassyear(), studyplanDTO.getSubjects());
	    Studyplan savedStudyplan = studyplanRepository.save(studyplan);
	    return ResponseEntity.status(HttpStatus.CREATED).body(savedStudyplan);
	}

	@GetMapping("/studyplans/{id}")
    public Studyplan getStudyplanById(@PathVariable Long id) {
        return studyplanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("studyplan not found with ID: " + id));
    }
	@PutMapping("/studyplans/{id}")
	public ResponseEntity<Studyplan> updateStudyplan(@PathVariable Long id, @RequestBody Studyplan updatedStudyplan) {
	    return studyplanRepository.findById(id)
	            .map(studyplan -> {
	                studyplan.setStudyplanname(updatedStudyplan.getStudyplanname());
	                studyplan.setClassyear(updatedStudyplan.getClassyear());
	                
	                // Clear existing subjects to avoid orphan deletion
	                studyplan.getSubjects().clear();
	                
	                // Update subjects individually
	                for (Subject subject : updatedStudyplan.getSubjects()) {
	                    studyplan.addSubject(subject);
	                }
	                
	                return ResponseEntity.ok(studyplanRepository.save(studyplan));
	            })
	            .orElseThrow(() -> new ResourceNotFound("Study plan not found with ID: " + id));
	}
	@PutMapping("/studyplans/essaie/{id}")
	public ResponseEntity<Studyplan> updateStudyplans(@PathVariable Long id, @RequestBody Studyplan updatedStudyplan) {
	    return studyplanRepository.findById(id)
	            .map(studyplan -> {
	                studyplan.setStudyplanname(updatedStudyplan.getStudyplanname());
	                studyplan.setClassyear(updatedStudyplan.getClassyear());
	                // 👉 On ne touche pas aux subjects ici
	                return ResponseEntity.ok(studyplanRepository.save(studyplan));
	            })
	            .orElseThrow(() -> new ResourceNotFound("Study plan not found with ID: " + id));
	}

	@DeleteMapping("/studyplans/{id}")
	public ResponseEntity<?> deleteStudyplan(@PathVariable Long id) {
	    return studyplanRepository.findById(id)
	            .map(studyplan -> {
	                studyplanRepository.delete(studyplan);
	                return ResponseEntity.ok().build();
	            })
	            .orElseThrow(() -> new ResourceNotFound("Study plan not found with ID: " + id));
	}
	@GetMapping("/studyplans/{studyplanId}/subjects")
	public ResponseEntity<List<Subject>> getSubjectsByStudyplanId(@PathVariable Long studyplanId) {
	    Studyplan studyplan = studyplanRepository.findById(studyplanId)
	            .orElseThrow(() -> new ResourceNotFound("Study plan not found with ID: " + studyplanId));
	    
	    List<Subject> subjects = studyplan.getSubjects();
	    
	    return ResponseEntity.ok(subjects);
	}
	@GetMapping("studyplans/by-classyear/{classyearId}")
    public List<Studyplan> getStudyPlansByClassYear(@PathVariable Long classyearId) {
        return studyplanRepository.findByClassyearId(classyearId);
    }

}
