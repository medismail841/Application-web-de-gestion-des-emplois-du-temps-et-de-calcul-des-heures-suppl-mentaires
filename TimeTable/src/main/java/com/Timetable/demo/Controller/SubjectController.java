package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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

import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.Studyplan;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.SubjectDTO;
import com.Timetable.demo.Model.SubjectProfAssignment;
import com.Timetable.demo.Model.SubjectSchedule;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Model.UpdateSubjectDTO;
import com.Timetable.demo.Repository.ClassroomRepository;
import com.Timetable.demo.Repository.SimpleEventGrpRepository;
import com.Timetable.demo.Repository.StudyplanRepository;
import com.Timetable.demo.Repository.SubjectProfAssignmentRepository;
import com.Timetable.demo.Repository.SubjectRepository;
import com.Timetable.demo.Repository.TeacherRepository;
import com.Timetable.demo.Service.SubjectService;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class SubjectController {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private StudyplanRepository studyplanRepository;

    @Autowired
    private ClassroomRepository classroomRepository;
    
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private SimpleEventGrpRepository simpleEventGrpRepository;
        
    @Autowired
    private SubjectService subjectService;

    
    @Autowired
    private SubjectProfAssignmentRepository subjectProfAssignmentRepository;

    
    private void calculerGroupesAssignes(Subject subject) {
        // === Calcul grpcoursassignees ===
        double coursNumerator = subject.getProfAssignments().stream()
            .mapToDouble(a -> a.getNbrGroupescours() * a.getNbrSemaines())
            .sum();
 
        int annexNbrGrpCours = 1;
        int nbrSemainesSchedules = subject.getSubjectSchedules().stream()
            .mapToInt(SubjectSchedule::getNbrSemaines)
            .sum();

        if (subject.getStudyplan() != null && subject.getStudyplan().getClassyear() != null
            && subject.getStudyplan().getClassyear().getAnnex1() != null) {
            annexNbrGrpCours = subject.getStudyplan().getClassyear().getAnnex1().getNbrgrpCours();
        }

        double grpcoursassignees = (annexNbrGrpCours != 0 && nbrSemainesSchedules != 0)
            ? coursNumerator / (annexNbrGrpCours * nbrSemainesSchedules)
            : 0;

        subject.setGrpcoursassignees(grpcoursassignees);

        // === Calcul grptdassignees ===
        double tdNumerator = subject.getProfAssignments().stream()
            .mapToDouble(a -> a.getNbrGroupestd() * a.getNbrSemaines())
            .sum();

        int annexNbrGrpTd = 1;
        if (subject.getStudyplan().getClassyear().getAnnex1() != null) {
            annexNbrGrpTd = subject.getStudyplan().getClassyear().getAnnex1().getNbrgrpTd();
        }

        double grptdassignees = (annexNbrGrpTd != 0 && nbrSemainesSchedules != 0)
            ? tdNumerator / (annexNbrGrpTd * nbrSemainesSchedules)
            : 0;

        subject.setGrptdassignees(grptdassignees);

        // === Calcul grptpassignees ===
        double tpNumerator = subject.getProfAssignments().stream()
            .mapToDouble(a -> a.getNbrGroupestp() * a.getNbrSemaines())
            .sum();

        int annexNbrGrpTp = 1;
        if (subject.getStudyplan().getClassyear().getAnnex1() != null) {
            annexNbrGrpTp = subject.getStudyplan().getClassyear().getAnnex1().getNbrgrpTp();
        }

        double grptpassignees = (annexNbrGrpTp != 0 && nbrSemainesSchedules != 0)
            ? tpNumerator / (annexNbrGrpTp * nbrSemainesSchedules)
            : 0;

        subject.setGrptpassignees(grptpassignees);
    }
    

    @DeleteMapping("/assign-prof/{id}")
    public ResponseEntity<Void> deleteProfAssignment(@PathVariable Long id) {
        Optional<SubjectProfAssignment> assignmentOpt = subjectProfAssignmentRepository.findById(id);
        
        if (assignmentOpt.isPresent()) {
            SubjectProfAssignment assignment = assignmentOpt.get();
            Subject subject = assignment.getSubject(); // 🧩 Récupération du sujet avant la suppression

            subjectProfAssignmentRepository.deleteById(id); // 🗑️ Suppression de l'affectation

            // 🔁 Recalcul après suppression
            Subject updatedSubject = subjectRepository.findById(subject.getId()).orElse(null);
            if (updatedSubject != null) {
                calculerGroupesAssignes(updatedSubject);
                subjectRepository.save(updatedSubject); // 💾 Sauvegarde du sujet mis à jour
            }

            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    
    @PostMapping("/assign-prof/{subjectId}")
    public ResponseEntity<SubjectProfAssignment> assignProfToSubject(
            @PathVariable Long subjectId,
            @RequestBody Map<String, Object> requestData) {

        // 🧩 Récupération de la matière par son ID
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        // 🧩 Récupération de l'enseignant via son ID
        Long profId = Long.parseLong(requestData.get("profId").toString());
        Teacher teacher = teacherRepository.findById(profId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        // 🎯 Création de l'affectation
        SubjectProfAssignment assignment = new SubjectProfAssignment();
        assignment.setSubject(subject);
        assignment.setProf(teacher);
        assignment.setNbrGroupescours(Integer.parseInt(requestData.get("nbrGroupescours").toString()));
        assignment.setNbrGroupestd(Integer.parseInt(requestData.get("nbrGroupestd").toString()));
        assignment.setNbrGroupestp(Integer.parseInt(requestData.get("nbrGroupestp").toString()));
        assignment.setNbrSemaines(Integer.parseInt(requestData.get("nbrSemaines").toString()));


     // 💾 Sauvegarde de l’affectation
        subjectProfAssignmentRepository.save(assignment);

        // 🔁 Recharge le sujet avec les nouvelles affectations mises à jour
        subject = subjectRepository.findById(subjectId).orElseThrow();

        // 🧠 Recalcul et sauvegarde
        calculerGroupesAssignes(subject);
        subjectRepository.save(subject);
        return ResponseEntity.ok(assignment);
    }


    @PostMapping("/subjects")
    public ResponseEntity<Subject> createSubject(@RequestBody SubjectDTO subjectDTO) {
        Subject subject = new Subject();
        subject.setSubjectName(subjectDTO.getSubjectName());
        subject.setHourlyLoad(subjectDTO.getHourlyLoad());
        subject.setGrpcoursassignees(0.0);
        subject.setGrptdassignees(0.0);
        subject.setGrptpassignees(0.0);
        subject.setClassroomType(subjectDTO.getClassroomType());  // <= AJOUT ICI ✅

        if (subjectDTO.getStudyplanId() != null) {
            Studyplan studyplan = studyplanRepository.findById(subjectDTO.getStudyplanId()).orElse(null);
            subject.setStudyplan(studyplan);
        }

        if (subjectDTO.getClassroomType() != null) {
            List<Classroom> classrooms = classroomRepository.findByType(subjectDTO.getClassroomType());
            subject.setClassrooms(classrooms);
        }

        Subject savedSubject = subjectRepository.save(subject);
        return new ResponseEntity<>(savedSubject, HttpStatus.CREATED);
    }

    
    
    @PutMapping("/subjects/{id}")
    public ResponseEntity<Subject> updateSubject(@PathVariable Long id, @RequestBody SubjectDTO subjectDTO) {
        Optional<Subject> subjectOpt = subjectRepository.findById(id);
        if (!subjectOpt.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Subject subject = subjectOpt.get();
        subject.setSubjectName(subjectDTO.getSubjectName());
        subject.setHourlyLoad(subjectDTO.getHourlyLoad());
        subject.setGrpcoursassignees(subjectDTO.getGrpcoursassignees());
        subject.setGrptdassignees(subjectDTO.getGrptdassignees());
        subject.setGrptpassignees(subjectDTO.getGrptpassignees());
        subject.setClassroomType(subjectDTO.getClassroomType());  // <= AJOUT ICI ✅

        if (subjectDTO.getStudyplanId() != null) {
            Studyplan studyplan = studyplanRepository.findById(subjectDTO.getStudyplanId()).orElse(null);
            subject.setStudyplan(studyplan);
        }

        Subject updatedSubject = subjectRepository.save(subject);
        return new ResponseEntity<>(updatedSubject, HttpStatus.OK);
    }
    
    
//    @PutMapping("/subjects/update-full/{id}")
//    public ResponseEntity<Subject> updateFullSubject(@PathVariable Long id, @RequestBody UpdateSubjectDTO updateDTO) {
//        Optional<Subject> subjectOpt = subjectRepository.findById(id);
//        if (!subjectOpt.isPresent()) {
//            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//        }
//
//        Subject subject = subjectOpt.get();
//        subject.setSubjectName(updateDTO.getSubjectName());
//        subject.setHourlyLoad(updateDTO.getHourlyLoad());
//        subject.setClassroomType(updateDTO.getClassroomType());
//
//        if (updateDTO.getStudyplan() != null && updateDTO.getStudyplan().getId() != null) {
//            Studyplan studyplan = studyplanRepository.findById(updateDTO.getStudyplan().getId()).orElse(null);
//            subject.setStudyplan(studyplan);
//        }
//
//        Subject updatedSubject = subjectRepository.save(subject);
//        return new ResponseEntity<>(updatedSubject, HttpStatus.OK);
//    }

    
    @DeleteMapping("/subjects/{id}")
    public ResponseEntity<String> deleteSubject(@PathVariable Long id) {
        try {
            // Check if the subject exists
            if (subjectRepository.existsById(id)) {
                // If the subject exists, delete it
                subjectRepository.deleteById(id);
                return ResponseEntity.noContent().build(); // 204 No Content
            } else {
                // If the subject does not exist, return a not found response
                return new ResponseEntity<>("Subject with ID " + id + " not found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            // If an error occurs during deletion, return a server error response
            return new ResponseEntity<>("Failed to delete subject with ID " + id, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    
    
    @GetMapping("/subjects")
    public List<Subject> getAllSubjects() {
        List<Subject> subjects = subjectRepository.findAllWithStudyplan();
        for (Subject subject : subjects) {
            calculerGroupesAssignes(subject);  // Met à jour les champs calculés
        }
        return subjects;
    }
    
    @PutMapping("/assign-prof/{id}")
    public ResponseEntity<?> modifierAssignationProfMatiere(
            @PathVariable Long id,
            @RequestBody Map<String, Object> requestData) {
        
        Optional<SubjectProfAssignment> assignmentOpt = subjectProfAssignmentRepository.findById(id);
        if (!assignmentOpt.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Assignation non trouvée");
        }
        
        SubjectProfAssignment assignment = assignmentOpt.get();

        try {
            // On récupère la matière liée à cette affectation
            Subject subject = assignment.getSubject();
            
            // Mise à jour des champs de l'affectation selon requestData
            if (requestData.containsKey("profId")) {
                Long profId = Long.parseLong(requestData.get("profId").toString());
                Teacher teacher = teacherRepository.findById(profId)
                        .orElseThrow(() -> new RuntimeException("Teacher not found"));
                assignment.setProf(teacher);
            }
            if (requestData.containsKey("nbrGroupescours")) {
                assignment.setNbrGroupescours(Integer.parseInt(requestData.get("nbrGroupescours").toString()));
            }
            if (requestData.containsKey("nbrGroupestd")) {
                assignment.setNbrGroupestd(Integer.parseInt(requestData.get("nbrGroupestd").toString()));
            }
            if (requestData.containsKey("nbrGroupestp")) {
                assignment.setNbrGroupestp(Integer.parseInt(requestData.get("nbrGroupestp").toString()));
            }
            if (requestData.containsKey("nbrSemaines")) {
                assignment.setNbrSemaines(Integer.parseInt(requestData.get("nbrSemaines").toString()));
            }
            
            // Sauvegarde de l'affectation modifiée
            subjectProfAssignmentRepository.save(assignment);
            
            // Recalcul des groupes assignés sur la matière liée
            // (recharge pour être sûr d’avoir les données fraîches)
            subject = subjectRepository.findById(subject.getId()).orElseThrow();
            calculerGroupesAssignes(subject);
            subjectRepository.save(subject);
            
            return ResponseEntity.ok(assignment);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la modification : " + e.getMessage());
        }
    }

    
    @GetMapping("/subjects/by-studyplan/{studyplanId}")
    public List<Subject> getSubjectsByStudyPlanId(@PathVariable Long studyplanId) {
        List<Subject> subjects = subjectRepository.findByStudyplanId(studyplanId);
        for (Subject subject : subjects) {
            calculerGroupesAssignes(subject);  // Met à jour les champs calculés
        }
        return subjects;
    }
    //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
  


  
    @GetMapping("/{id}/horaire")
    public ResponseEntity<List<SubjectSchedule>> getHorairesBySubjectId(@PathVariable Long id) {
        Optional<Subject> subjectOpt = subjectRepository.findById(id);
        if (subjectOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Subject subject = subjectOpt.get();
        List<SubjectSchedule> horaires = subject.getSubjectSchedules();  // <-- ici
        return ResponseEntity.ok(horaires);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Subject> getSubjectWithDetails(@PathVariable Long id) {
        Optional<Subject> subjectOpt = subjectRepository.findByIdWithAllRelations(id);
        
        if (subjectOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(subjectOpt.get());
    }

    @GetMapping("/subjects/byDiploma/{diplomaId}")
    public List<Subject> getSubjectsByDiploma(@PathVariable Long diplomaId) {
        return subjectService.findSubjectsByDiplomaId(diplomaId);
    }
  
    
    @GetMapping("/subjects/byClass/{classyearId}")
    public List<Subject> getSubjectsByClassyearId(@PathVariable Long classyearId) {
    	return subjectService.findSubjectsByClassyearId(classyearId);
      
    
    }


   

 

    

    @GetMapping("/subjects/{studyplanId}")
    public List<Subject> getSubjectsByStudyplanId(@PathVariable Long studyplanId) {
        return subjectRepository.findByStudyplanId(studyplanId);
    }
 

    @PostMapping("/subjects/{subjectId}/classrooms/{type}")
    public ResponseEntity<String> addClassroomsByTypeToSubject(
            @PathVariable Long subjectId,
            @PathVariable String type) {
        // Find the subject by ID
        Subject subject = subjectRepository.findById(subjectId).orElse(null);
        if (subject == null) {
            return new ResponseEntity<>("Subject with ID " + subjectId + " not found", HttpStatus.NOT_FOUND);
        }

        // Find classrooms by type
        List<Classroom> classrooms = classroomRepository.findByType(type); 
        if (classrooms.isEmpty()) {
            return new ResponseEntity<>("No classrooms found with type " + type, HttpStatus.NOT_FOUND);
        }

        // Associate the classrooms with the subject
        subject.getClassrooms().addAll(classrooms);
        subjectRepository.save(subject);

        return new ResponseEntity<>("Classrooms of type " + type + " have been added to Subject with ID " + subjectId, HttpStatus.OK);
    }
//    @PostMapping("/subjects/{subjectId}/horaire")
//    public ResponseEntity<?> createHoraireForSubject(
//            @PathVariable Long subjectId,
//            @RequestBody SubjectSchedule horaire) {
//
//        Optional<Subject> optionalSubject = subjectRepository.findById(subjectId);
//        if (optionalSubject.isEmpty()) {
//            return new ResponseEntity<>("Subject not found", HttpStatus.NOT_FOUND);
//        }
//
//        Subject subject = optionalSubject.get();
//
//        // On associe l'horaire au subject (côté Java uniquement)
//        subject.setHoraireEnseignement(horaire);
//
//        // Sauvegarde en cascade car Subject contient HoraireEnseignement avec cascade = ALL
//        subjectRepository.save(subject);
//
//        return new ResponseEntity<>(horaire, HttpStatus.CREATED);
//    }
   


    
   /*

    @PostMapping("/subjects/{id}/update-actual-hourly-load")
    public ResponseEntity<String> updateActualHourlyLoad(@PathVariable Long id) {
    	// 1. Récupérer le Subject par son ID
    	Subject subject = subjectRepository.findById(id).orElse(null);
    	if (subject == null) {
    	    return new ResponseEntity<>("Subject not found", HttpStatus.NOT_FOUND);
    	}

    	// 2. Récupérer tous les SimpleEventGrp liés à ce Subject
    	List<SimpleEventGrp> events = simpleEventGrpRepository.findBySubject(subject);

    	// 3. Calculer la durée totale en minutes
    	long totalMinutes = 0;
    	for (SimpleEventGrp event : events) {
    	    if (event.getStart() != null && event.getEnd() != null) {
    	        totalMinutes += Duration.between(event.getStart(), event.getEnd()).toMinutes();
    	    }
    	}

    	// 4. Convertir en heures et mettre à jour le champ
    	int totalHours = (int) (totalMinutes / 60);
    	subject.setActualHourlyLoad(totalHours);

    	// 5. Sauvegarder le subject mis à jour
    	subjectRepository.save(subject);


        return new ResponseEntity<>("Updated actual hourly load to " + totalHours + " hours", HttpStatus.OK);
    }*/
    
}