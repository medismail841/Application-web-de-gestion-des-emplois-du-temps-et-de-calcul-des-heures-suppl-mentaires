package com.Timetable.demo.Controller;

import java.util.List;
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

import com.Timetable.demo.Model.SimpleEvent;
import com.Timetable.demo.Repository.SimpleEventRepository;
import com.Timetable.demo.Service.EventFilterService;
import com.Timetable.demo.Service.TimetableService;

@RestController
@RequestMapping("/timetable")
public class TimetableController {

    @Autowired
    private TimetableService timetableService;
    @Autowired
    private EventFilterService eventFilterService;  // Injection du service de filtrage

    @Autowired
    private SimpleEventRepository simpleEventRepository;

    // GET: Récupérer tous les événements
    @GetMapping
    public List<SimpleEvent> getAllEvents() throws Exception {
        List<SimpleEvent> events = simpleEventRepository.findAll();
        if (events.isEmpty()) {
            // Charger depuis le XML uniquement si la base est vide
            events = timetableService.getGroupedTimetable();
        }
        
        /*
         GET /timetable est intelligent → il regarde si la base est vide

		Si oui → il charge depuis XML une seule fois
		
		Si non → il retourne juste ce qu’il y a en base
		
		Tu évites toute duplication et toute logique incohérente*/
         
        return events;
    }

 // Méthode pour récupérer les événements par ID d'enseignant
    @GetMapping("/teacher/{teacherId}")
    public List<SimpleEvent> getEventsByTeacherId(@PathVariable Long teacherId) {
        return eventFilterService.getAllEventsForTeacher(teacherId);  // Appeler la méthode du service
    }
    
    
    
    @GetMapping("/group/{groupId}")
    public List<SimpleEvent> getEventsByGroupId(@PathVariable Long groupId) {
        return eventFilterService.getAllEventsForGroup(groupId);
    }
   
    // PUT: Mettre à jour un événement en fonction de son ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Long id, @RequestBody SimpleEvent updatedEvent) {
        Optional<SimpleEvent> existingEventOptional = simpleEventRepository.findById(id);

        if (!existingEventOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        SimpleEvent existingEvent = existingEventOptional.get();
        Long classGroupId = existingEvent.getClassgroup().getId(); // ⚠️ Assure-toi que ça existe

        // Vérifier les conflits d'horaire pour le groupe
        List<SimpleEvent> groupEvents = simpleEventRepository.findByClassgroup_Id(classGroupId)
            .stream()
            .filter(event -> !event.getId().equals(id)) // Exclure l'événement en cours de modification
            .toList();

        for (SimpleEvent event : groupEvents) {
            boolean overlap = updatedEvent.getStart().isBefore(event.getEnd()) && updatedEvent.getEnd().isAfter(event.getStart());
            if (overlap) {
                return ResponseEntity.badRequest().body("GROUP_CONFLICT");
            }
        }

        // Vérifier les conflits de salle
        Long classroomId = updatedEvent.getClassroom().getId();
        List<SimpleEvent> classroomEvents = simpleEventRepository.findByClassroom_Id(classroomId)
            .stream()
            .filter(event -> !event.getId().equals(id)) // Exclure l'événement en cours de modification
            .toList();

        for (SimpleEvent event : classroomEvents) {
            boolean overlap = updatedEvent.getStart().isBefore(event.getEnd()) && updatedEvent.getEnd().isAfter(event.getStart());
            if (overlap) {
                return ResponseEntity.badRequest().body("SALLE_CONFLICT");
            }
        }

        // Mettre à jour l'événement s'il n'y a pas de conflits
        existingEvent.setStart(updatedEvent.getStart());
        existingEvent.setEnd(updatedEvent.getEnd());
        existingEvent.setTitle(updatedEvent.getTitle());
        existingEvent.setSubject(updatedEvent.getSubject());
        existingEvent.setTeacher(updatedEvent.getTeacher());
        existingEvent.setClassgroup(updatedEvent.getClassgroup());
        existingEvent.setClassroom(updatedEvent.getClassroom());

        simpleEventRepository.save(existingEvent);

        return ResponseEntity.ok().build();
    }


    /*public ResponseEntity<?> updateEvent(@PathVariable Long id, @RequestBody SimpleEvent updatedEvent) {
        Optional<SimpleEvent> existingEventOptional = simpleEventRepository.findById(id);

        if (!existingEventOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        SimpleEvent existingEvent = existingEventOptional.get();
        Long classGroupId = existingEvent.getClassgroup().getId(); // ⚠️ Assure-toi que ça existe

        List<SimpleEvent> groupEvents = simpleEventRepository.findByClassgroup_Id(classGroupId)
            .stream()
            .filter(event -> !event.getId().equals(id)) // Exclure celui qu'on déplace
            .toList();

        for (SimpleEvent event : groupEvents) {
            boolean overlap = updatedEvent.getStart().isBefore(event.getEnd()) &&
                              updatedEvent.getEnd().isAfter(event.getStart());

            if (overlap) {
                System.out.println("🚫 Conflit détecté : le groupe " + classGroupId +
                    " a déjà un cours de " + event.getStart() + " à " + event.getEnd());
                return ResponseEntity.badRequest().body("❌ Conflit d'horaire avec un autre événement du groupe.");
            }
        }

        // ✅ Aucun conflit, on met à jour
        existingEvent.setStart(updatedEvent.getStart());
        existingEvent.setEnd(updatedEvent.getEnd());
        existingEvent.setTitle(updatedEvent.getTitle());

        SimpleEvent savedEvent = simpleEventRepository.save(existingEvent);
        return ResponseEntity.ok(savedEvent);
    }*/


    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (!simpleEventRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        simpleEventRepository.deleteById(id);
        return ResponseEntity.noContent().build();  // ou ok().build()
    }

}
