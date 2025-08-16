package com.Timetable.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.Timetable.demo.Model.Activity;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.PreEvent;
import com.Timetable.demo.Repository.ActivityRepository;
import com.Timetable.demo.Repository.ClassroomRepository;

@Service
public class HourSlotExtractor {

    private final ActivityRepository activityRepository;
    private final ClassroomRepository classroomRepository;  // Correction ici

    // Constructor injection avec @Autowired
    @Autowired
    public HourSlotExtractor(ActivityRepository activityRepository, ClassroomRepository classroomRepository) {
        this.activityRepository = activityRepository;
        this.classroomRepository = classroomRepository;  // Correction ici
    }

    // Méthode pour extraire les heures et activités du document XML
    public List<PreEvent> extractHours(Document document) {
        List<PreEvent> events = new ArrayList<>();
        NodeList teacherList = document.getElementsByTagName("Teacher");

        for (int i = 0; i < teacherList.getLength(); i++) {
            Node teacherNode = teacherList.item(i);
            if (teacherNode.getNodeType() == Node.ELEMENT_NODE) {
                Element teacherElement = (Element) teacherNode;
                String teacherName = teacherElement.getAttribute("name");

                NodeList dayList = teacherElement.getElementsByTagName("Day");
                for (int j = 0; j < dayList.getLength(); j++) {
                    Node dayNode = dayList.item(j);
                    if (dayNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element dayElement = (Element) dayNode;
                        String dayName = dayElement.getAttribute("name");

                        NodeList hourList = dayElement.getElementsByTagName("Hour");
                        for (int k = 0; k < hourList.getLength(); k++) {
                            Node hourNode = hourList.item(k);
                            if (hourNode.getNodeType() == Node.ELEMENT_NODE) {
                                Element hourElement = (Element) hourNode;
                                String hourName = hourElement.getAttribute("name");

                                NodeList activityList = hourElement.getElementsByTagName("Activity");
                                for (int l = 0; l < activityList.getLength(); l++) {
                                    Node activityNode = activityList.item(l);
                                    Element activityElement = (Element) activityNode;
                                    String activityIdStr = activityElement.getAttribute("id");

                                    Long activityId = null;
                                    try {
                                        activityId = Long.parseLong(activityIdStr);  // Convertir en Long
                                    } catch (NumberFormatException e) {
                                        System.err.println("Invalid activity ID: " + activityIdStr);
                                    }

                                    int duration = 0;
                                    Long subjectId = null;
                                    Long groupId = null;
                                    Long teacherId = null;
                                    Long roomId = null;  // Ajouter l'ID de la salle

                                    if (activityId != null) {
                                        Activity activity = activityRepository.findById(activityId).orElse(null);
                                        if (activity != null) {
                                            duration = activity.getDuration();
                                            subjectId = activity.getSubject().getId();
                                            groupId = activity.getClassgroup().getId();
                                            teacherId = activity.getTeacher().getId();
                                        }
                                    }

                                    // Extraire le nom de la salle et récupérer son ID
                                    NodeList roomList = hourElement.getElementsByTagName("Room");
                                    for (int m = 0; m < roomList.getLength(); m++) {
                                        Node roomNode = roomList.item(m);
                                        if (roomNode.getNodeType() == Node.ELEMENT_NODE) {
                                            Element roomElement = (Element) roomNode;
                                            String roomName = roomElement.getAttribute("name");

                                            // Rechercher l'ID de la salle dans la base de données
                                            Classroom room = classroomRepository.findByClassname(roomName);
                                            if (room != null) {
                                                roomId = room.getId();
                                            }
                                        }
                                    }
                                    
                                    
                                  

                                    // Créer un nouvel objet PreEvent avec toutes les informations
                                    PreEvent event = new PreEvent(
                                            teacherName, dayName, hourName,
                                            activityId, duration, subjectId, groupId, teacherId, roomId
                                    );
                                    events.add(event);
                                }
                            }
                        }
                    }
                }
            }
        }
        return events;
    }
}
