package com.Timetable.demo.Service;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;

import com.Timetable.demo.Model.PreEvent;
import com.Timetable.demo.Model.PreEventGrp;
import com.Timetable.demo.Model.SimpleEvent;
import com.Timetable.demo.Model.SimpleEventGrp;
import com.Timetable.demo.Repository.SimpleEventGrpRepository;
import com.Timetable.demo.Repository.SimpleEventRepository;

@Service
public class TimetableService {

    @Autowired
    private XMLLoaderTeacher xmlLoader;

    @Autowired
    private HourSlotExtractor hourSlotExtractor;

    @Autowired
    private HourSlotGrouper hourSlotGrouper;
    
    @Autowired
    private SimpleEventRepository simpleEventRepository;
    
  

    @Autowired
    private HourSlotExtractorGrp hourSlotExtractorgrp;

    @Autowired
    private HourSlotGrouperGrp hourSlotGroupergrp;
    
    @Autowired
    private SimpleEventGrpRepository simpleEventGrpRepository;

    // Méthode pour obtenir l'emploi du temps regroupé
    public List<SimpleEvent> getGroupedTimetable() throws Exception {
        // Chemin absolu du fichier XML sur ton bureau
        String filePath = "C:\\Users\\User\\Desktop\\Project du emploi du temps\\FrontEnd\\src\\assets\\timetables\\data1-single\\data1_teachers.xml";  // Remplace par ton propre chemin

        // Charger le fichier XML
        Document document = xmlLoader.loadXML(filePath); 

        // Extraire les heures et les activités
        List<PreEvent> events = hourSlotExtractor.extractHours(document); 

        // Appliquer le regroupement des événements consécutifs et les sauvegarder
        hourSlotGrouper.groupAndSaveEvents(events);  // Appelle la méthode qui regroupe et sauvegarde les événements

        // Retourne les événements enregistrés dans la base de données
        return simpleEventRepository.findAll();
        
        
    } // Méthode pour obtenir l'emploi du temps regroupé
    
    
    
    public List<SimpleEventGrp> getGroupedTimetableGrp() throws Exception {
        // Chemin absolu du fichier XML sur ton bureau
        String filePath = "C:\\Users\\User\\Desktop\\Project du emploi du temps\\FrontEnd\\src\\assets\\timetables\\data1-single\\data1_subgroups.xml";  // Remplace par ton propre chemin

        // Charger le fichier XML
        Document document = xmlLoader.loadXML(filePath); 

        // Extraire les heures et les activités
        List<PreEventGrp> events = hourSlotExtractorgrp.extractHours(document); 

        // Appliquer le regroupement des événements consécutifs et les sauvegarder
        hourSlotGroupergrp.groupAndSaveEvents(events);  // Appelle la méthode qui regroupe et sauvegarde les événements

        // Retourne les événements enregistrés dans la base de données
        return simpleEventGrpRepository.findAll();
    }
    
    
    
    
    
    
    
    
    
    
    public int calculateWeeklyHoursForSubject(Long subjectId) {
        List<SimpleEventGrp> events = simpleEventGrpRepository.findBySubject_Id(subjectId);

        // On filtre seulement les événements de la semaine courante
        LocalDateTime now = LocalDateTime.now();
        LocalDate startOfWeek = now.toLocalDate().with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = now.toLocalDate().with(DayOfWeek.SUNDAY);

        int totalMinutes = 0;

        for (SimpleEventGrp event : events) {
            LocalDate eventDate = event.getStart().toLocalDate();
            if (!eventDate.isBefore(startOfWeek) && !eventDate.isAfter(endOfWeek)) {
                Duration duration = Duration.between(event.getStart(), event.getEnd());
                totalMinutes += duration.toMinutes();
            }
        }

        return totalMinutes / 60; // retour en heures
    }
    
    public int calculateWeeklyHoursForSubjectAndGroup(Long subjectId, Long groupId) {
        List<SimpleEventGrp> events = simpleEventGrpRepository.findBySubject_IdAndClassgroup_Id(subjectId, groupId);

        LocalDateTime now = LocalDateTime.now();
        LocalDate startOfWeek = now.toLocalDate().with(DayOfWeek.MONDAY);
        LocalDate endOfWeek = now.toLocalDate().with(DayOfWeek.SUNDAY);

        int totalMinutes = 0;

        for (SimpleEventGrp event : events) {
            LocalDate eventDate = event.getStart().toLocalDate();
            if (!eventDate.isBefore(startOfWeek) && !eventDate.isAfter(endOfWeek)) {
                Duration duration = Duration.between(event.getStart(), event.getEnd());
                totalMinutes += duration.toMinutes();
            }
        }

        return totalMinutes / 60;
    }


}

    