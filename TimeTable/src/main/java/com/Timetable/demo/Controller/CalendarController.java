package com.Timetable.demo.Controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Activity;
import com.Timetable.demo.Repository.ActivityRepository;
import com.Timetable.demo.dto.CalendarEventDTO;

import io.micrometer.observation.Observation.Event;

@RestController
@RequestMapping("/api/calendar")
public class CalendarController {

    @Autowired
    private ActivityRepository activityRepository;

    @GetMapping
    public List<CalendarEventDTO> getCalendarEvents() {
        List<Activity> activities = activityRepository.findAll();

        List<CalendarEventDTO> events = new ArrayList<>();

        // Exemple de date de base pour démarrer le calendrier
        LocalDate baseDate = LocalDate.of(2025, 4, 21); // Lundi

        // Heure fictive de départ (8h00)
        LocalTime defaultStartTime = LocalTime.of(8, 0);

        int activityIndex = 0;

        for (Activity activity : activities) {
            // Décaler les activités d'un jour à chaque fois (Lundi, Mardi, ...)
            LocalDate activityDate = baseDate.plusDays(activityIndex);

            // Assurer que la durée est bien en minutes, si elle est en heures, la convertir en minutes
            int durationInMinutes = activity.getDuration() * 60; // Si la durée est en heures

            // Calculer l'heure de début
            LocalDateTime start = LocalDateTime.of(activityDate, defaultStartTime);

            // Calculer l'heure de fin en ajoutant la durée en minutes
            LocalDateTime end = start.plusMinutes(durationInMinutes); // Utilisation de la durée en minutes

            String title = activity.getSubject().getSubjectName() + " - " + activity.getTeacher().getFirstName();

            events.add(new CalendarEventDTO(
                title,
                start.toString(), // format ISO-8601
                end.toString()
            ));

            activityIndex++;
        }

        return events;
    }
    
  
   

}

