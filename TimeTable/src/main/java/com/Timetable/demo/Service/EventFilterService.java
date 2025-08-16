package com.Timetable.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Timetable.demo.Model.SimpleEvent;
import com.Timetable.demo.Model.SimpleEventGrp;
import com.Timetable.demo.Repository.SimpleEventGrpRepository;
import com.Timetable.demo.Repository.SimpleEventRepository;

@Service
public class EventFilterService {

    
    @Autowired
    private SimpleEventRepository simpleEventRepository;
    
    @Autowired
    private SimpleEventGrpRepository simpleEventGrpRepository;
   
    // Méthode pour récupérer tous les événements d'un enseignant
    public  List<SimpleEvent> getAllEventsForTeacher(Long teacherId) {
        // Implémenter la logique de récupération des événements du professeur, par exemple :
        return simpleEventRepository.findByTeacher_Id(teacherId);  // Remplacer par une vraie méthode pour récupérer les événements
    }
    public List<SimpleEvent> getAllEventsForGroup(Long groupId) {
        return simpleEventRepository.findByClassgroup_Id(groupId);
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Méthode pour récupérer tous les événements d'un grp
    public List<SimpleEventGrp> getAllEventsForGrp(Long groupId) {
        List<SimpleEventGrp> events = simpleEventGrpRepository.findByClassgroup_Id(groupId);
        System.out.println(">>> getAllEventsForGrp groupeId = " + groupId + " --> nb events = " + events.size());
        return events;
    }

    
    
    public List<SimpleEventGrp> getAllEventsForteacher(Long teacherId) {
        return simpleEventGrpRepository.findByTeacher_Id(teacherId);
    }
    
  
   
  
   
}
