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

import com.Timetable.demo.Model.Availability;
import com.Timetable.demo.Model.Grade;
import com.Timetable.demo.Model.SubjectProfAssignment;
import com.Timetable.demo.Model.SubjectSchedule;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.AvailabilityRepository;
import com.Timetable.demo.Repository.GradeRepository;
import com.Timetable.demo.Repository.SubjectProfAssignmentRepository;
import com.Timetable.demo.Repository.TeacherRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class TeacherController {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private AvailabilityRepository availabilityRepository;
    
    @Autowired
    private GradeRepository gradeRepository;
    
    @Autowired
    private SubjectProfAssignmentRepository subjectProfAssignmentRepository;

    // Get all teachers
    @GetMapping("/teachers")
    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = teacherRepository.findAll();

        for (Teacher teacher : teachers) {
            List<SubjectProfAssignment> assignments = subjectProfAssignmentRepository.findByProfId(teacher.getId());
            Grade grade = teacher.getGrade(); // ou autre méthode selon ta relation

			calculerChargesHoraires(teacher, assignments,grade);
        }

        return teachers;
    }



    // Create teacher
    @PostMapping("/teachers")
    public ResponseEntity<?> createTeacher(@RequestBody Teacher teacher) {
        // Check if there's already a Department Head for the given department
        if ("Department head".equals(teacher.getRole())) {
            Teacher existingDepartmentHead = teacherRepository.findDepartmentHeadByDepartmentName(teacher.getDepartmentName());
            if (existingDepartmentHead != null) {
                return ResponseEntity.badRequest().body("There can be only one Department Head per department.");
            }
        }
        Teacher savedTeacher = teacherRepository.save(teacher);
        return ResponseEntity.ok(savedTeacher);
    }

    // Find by id
    @GetMapping("/teachers/{id}")
    public Teacher getTeacherById(@PathVariable Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Teacher not found with ID: " + id));
    }

    // Update teacher
    @PutMapping("/teachers/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable Long id, @RequestBody Teacher teacherDetails) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Teacher not found with id: " + id));

        // Check if there's already a Department Head for the given department
        if ("Department head".equals(teacherDetails.getRole())) {
            Teacher existingDepartmentHead = teacherRepository.findDepartmentHeadByDepartmentName(teacherDetails.getDepartmentName());
            if (existingDepartmentHead != null && !existingDepartmentHead.getId().equals(id)) {
                return ResponseEntity.badRequest().body("There can be only one Department Head per department.");
            }
        }

        teacher.setFirstName(teacherDetails.getFirstName());
        teacher.setLastName(teacherDetails.getLastName());
        teacher.setEmail(teacherDetails.getEmail());
        // Set additional fields
        teacher.setNameAr(teacherDetails.getNameAr());
        teacher.setLastNameAr(teacherDetails.getLastNameAr());
        teacher.setDateOfBirth(teacherDetails.getDateOfBirth());
        teacher.setDateOfRecruitment(teacherDetails.getDateOfRecruitment());
        teacher.setAddress(teacherDetails.getAddress());
        teacher.setPhoneNumber(teacherDetails.getPhoneNumber());
        teacher.setRole(teacherDetails.getRole());
        teacher.setDepartmentName(teacherDetails.getDepartmentName());
        teacher.setLogin(teacherDetails.getLogin());
        teacher.setPassword(teacherDetails.getPassword());
        teacher.setGender(teacherDetails.getGender());

        final Teacher updatedTeacher = teacherRepository.save(teacher);
        return ResponseEntity.ok(updatedTeacher);
    }

    // Delete teacher
    @DeleteMapping("/teachers/{id}")
    public Map<String, Boolean> deleteTeacher(@PathVariable Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Teacher not found with ID: " + id));

        // Fetch and delete associated availabilities
        List<Availability> availabilities = availabilityRepository.findByTeacherId(id);
        availabilityRepository.deleteAll(availabilities);

        teacherRepository.delete(teacher);

        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return response;
    }
    
    @PutMapping("/teachers/{teacherId}/grade")
    public ResponseEntity<?> updateTeacherGrade(@PathVariable Long teacherId, @RequestBody Map<String, Long> body) {
        Long gradeId = body.get("gradeId");

        Teacher teacher = teacherRepository.findById(teacherId)
            .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Grade grade = gradeRepository.findById(gradeId)
            .orElseThrow(() -> new RuntimeException("Grade not found"));

        teacher.setGrade(grade);
        teacherRepository.save(teacher);

        return ResponseEntity.ok().build();
    }

    
    ///////////////////////////////////
    public void calculerChargesHoraires(Teacher teacher, List<SubjectProfAssignment> assignments, Grade grade) {
        if (assignments == null || assignments.isEmpty()) {
            teacher.setChargeHoraireTP(0);
            teacher.setChargeHoraireTD(0);
            teacher.setChargeHoraireCours(0);
            teacher.setHeuresSupplementaires(0); // ne pas oublier de mettre à 0 aussi ici

            return;
        }

        double totalTP = 0;
        double totalTD = 0;
        double totalCours = 0;

        for (SubjectProfAssignment assignment : assignments) {
            List<SubjectSchedule> schedules = assignment.getSubject().getSubjectSchedules();
            for (SubjectSchedule schedule : schedules) {
                totalTP += assignment.getNbrGroupestp()*assignment.getNbrSemaines() * schedule.getDureeTP();
                totalTD += assignment.getNbrGroupestd()*assignment.getNbrSemaines() * schedule.getDureeTD();
                totalCours += assignment.getNbrGroupescours()*assignment.getNbrSemaines() * schedule.getDureeCours();
            }
        }

        teacher.setChargeHoraireTP(totalTP);
        teacher.setChargeHoraireTD(totalTD);
        teacher.setChargeHoraireCours(totalCours);
        
        // Calcule des heures supplémentaires
        double totalSupplementaires = ((totalTP*grade.getTauxConversionTP()) + (totalTD *grade.getTauxConversionTD())+( totalCours*grade.getTauxConversionCours())-grade.getHeuresRequises());
//        double net = (totalSupplementaires) / (
//        	    (totalTP * grade.getTauxConversionTP()) +
//        	    (totalTD * grade.getTauxConversionTD()) +
//        	    (totalCours * grade.getTauxConversionCours())
//        	); 
        if (totalSupplementaires > grade.getLimiteHeuresSupplementaires()) {
            teacher.setHeuresSupplementaires(grade.getLimiteHeuresSupplementaires());
        } else {
            teacher.setHeuresSupplementaires(totalSupplementaires);
        }
        
        //nbrheur supp = ((chargetp*valgradetp+.....cours+.....td)-heuresrequies)/nbr totale
    }

}
