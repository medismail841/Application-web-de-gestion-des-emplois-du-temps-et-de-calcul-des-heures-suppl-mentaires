package com.Timetable.demo.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.SimpleEventGrp;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.SimpleEventGrpRepository;
import com.Timetable.demo.Service.EventFilterService;
import com.Timetable.demo.Service.TimetableService;

@RestController
@RequestMapping("/timetableG")
public class TimetableGrpController {

    @Autowired
    private TimetableService timetableService;

    @Autowired
    private EventFilterService eventFilterService;  // Injection du service de filtrage

    @Autowired
    private SimpleEventGrpRepository simpleEventGrpRepository;

    // GET: Récupérer tous les événements
    @GetMapping
    public List<SimpleEventGrp> getAllEvents() throws Exception {
        List<SimpleEventGrp> events = simpleEventGrpRepository.findAll();
        if (events.isEmpty()) {
            // Charger depuis le XML uniquement si la base est vide
            events = timetableService.getGroupedTimetableGrp();
        }
        
       
         
        return events;
    }
    
    @GetMapping("/charge-horaire/subject/{subjectId}")
    public int getWeeklyChargeHoraire(@PathVariable Long subjectId) {
        return timetableService.calculateWeeklyHoursForSubject(subjectId);
    }
  

    //les heures par enseignant pour subject 
    @GetMapping("/enseignants/subject/{subjectId}")
    public List<Map<String, Object>> getProfessorsAndHoursForSubject(@PathVariable Long subjectId) {
        List<SimpleEventGrp> events = simpleEventGrpRepository.findBySubject_Id(subjectId);
        Map<String, Integer> professorHours = new HashMap<>();

        // Parcourir les événements pour calculer les heures par enseignant
        for (SimpleEventGrp event : events) {
            Teacher teacher = event.getTeacher();
            if (teacher != null) {
                // Calculer la durée de l'événement en heures
                int hours = (int) event.getEventDurationInHours();  // Utilisation de la méthode pour obtenir les heures
                String fullName = teacher.getFirstName() + " " + teacher.getLastName();
                
                // Ajouter les heures à l'enseignant correspondant
                professorHours.put(fullName, professorHours.getOrDefault(fullName, 0) + hours);
            }
        }

        // Convertir la map en liste de maps contenant le nom de l'enseignant et les heures d'enseignement
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : professorHours.entrySet()) {
            Map<String, Object> professorInfo = new HashMap<>();
            professorInfo.put("name", entry.getKey());
            professorInfo.put("hours", entry.getValue());
            result.add(professorInfo);
        }

        return result;
    }


    // GET: Récupérer tous les événements d'un grp
    @GetMapping("/group/{groupId}")
    public List<SimpleEventGrp> getEventsByGroupId(@PathVariable Long groupId) {
        return eventFilterService.getAllEventsForGrp(groupId);
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Long id, @RequestBody SimpleEventGrp updatedEvent) {
        Optional<SimpleEventGrp> existingEventOptional = simpleEventGrpRepository.findById(id);

        if (!existingEventOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        SimpleEventGrp existingEvent = existingEventOptional.get();
        List<String> conflicts = new ArrayList<>();

        // Vérifier les conflits de professeur
        Long teacherId = updatedEvent.getTeacher().getId(); // ⚠️ updatedEvent ici
        List<SimpleEventGrp> groupEvents = simpleEventGrpRepository.findByTeacher_Id(teacherId)
            .stream()
            .filter(event -> !event.getId().equals(id))
            .toList();

        for (SimpleEventGrp event : groupEvents) {
            boolean overlap = updatedEvent.getStart().isBefore(event.getEnd()) && updatedEvent.getEnd().isAfter(event.getStart());
            if (overlap) {
                conflicts.add("TEACHER_CONFLICT");
                break;
            }
        }

        // Vérifier les conflits de salle
        Long classroomId = updatedEvent.getClassroom().getId();
        List<SimpleEventGrp> classroomEvents = simpleEventGrpRepository.findByClassroom_Id(classroomId)
            .stream()
            .filter(event -> !event.getId().equals(id))
            .toList();

        for (SimpleEventGrp event : classroomEvents) {
            boolean overlap = updatedEvent.getStart().isBefore(event.getEnd()) && updatedEvent.getEnd().isAfter(event.getStart());
            if (overlap) {
                conflicts.add("SALLE_CONFLICT");
                break;
            }
        }

        if (!conflicts.isEmpty()) {
            return ResponseEntity.badRequest().body(conflicts); // Renvoie la liste des conflits
        }

        // S'il n'y a pas de conflit, mise à jour
        existingEvent.setStart(updatedEvent.getStart());
        existingEvent.setEnd(updatedEvent.getEnd());
        existingEvent.setTitle(updatedEvent.getTitle());
        existingEvent.setSubject(updatedEvent.getSubject());
        existingEvent.setTeacher(updatedEvent.getTeacher());
        existingEvent.setClassgroup(updatedEvent.getClassgroup());
        existingEvent.setClassroom(updatedEvent.getClassroom());

        simpleEventGrpRepository.save(existingEvent);

        return ResponseEntity.ok().build();
    }

    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (!simpleEventGrpRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        simpleEventGrpRepository.deleteById(id);
        return ResponseEntity.noContent().build();  // ou ok().build()
    }
    
   
}