package com.Timetable.demo.Service;

import com.Timetable.demo.Model.Activity;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.PreEventGrp;
import com.Timetable.demo.Repository.ActivityRepository;
import com.Timetable.demo.Repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class HourSlotExtractorGrp {

    private final ActivityRepository activityRepository;
    private final ClassroomRepository classroomRepository;

    @Autowired
    public HourSlotExtractorGrp(ActivityRepository activityRepository, ClassroomRepository classroomRepository) {
        this.activityRepository = activityRepository;
        this.classroomRepository = classroomRepository;
    }

    public List<PreEventGrp> extractHours(Document document) {
        List<PreEventGrp> events = new ArrayList<>();
        NodeList groupList = document.getElementsByTagName("Subgroup");

        System.out.println(">>> Nombre de groupes trouvés : " + groupList.getLength());

        for (int i = 0; i < groupList.getLength(); i++) {
            Node groupNode = groupList.item(i);
            if (groupNode.getNodeType() == Node.ELEMENT_NODE) {
                Element groupElement = (Element) groupNode;
                String groupeName = groupElement.getAttribute("name");
                System.out.println(">>> Traitement du groupe : " + groupeName);

                NodeList dayList = groupElement.getElementsByTagName("Day");
                System.out.println(">>> Nombre de jours trouvés pour le groupe " + groupeName + " : " + dayList.getLength());

                for (int j = 0; j < dayList.getLength(); j++) {
                    Element dayElement = (Element) dayList.item(j);
                    String dayName = dayElement.getAttribute("name");
                    System.out.println(">>> Traitement du jour : " + dayName);

                    NodeList hourList = dayElement.getElementsByTagName("Hour");
                    System.out.println(">>> Nombre d'heures trouvées pour le jour " + dayName + " : " + hourList.getLength());

                    for (int k = 0; k < hourList.getLength(); k++) {
                        Element hourElement = (Element) hourList.item(k);
                        String hourName = hourElement.getAttribute("name");
                        System.out.println(">>> Traitement de l'heure : " + hourName);

                        NodeList activityList = hourElement.getElementsByTagName("Activity");
                        System.out.println(">>> Nombre d'activités trouvées pour l'heure " + hourName + " : " + activityList.getLength());

                        for (int l = 0; l < activityList.getLength(); l++) {
                            Element activityElement = (Element) activityList.item(l);
                            String activityIdStr = activityElement.getAttribute("id");
                            System.out.println(">>> Traitement de l'activité ID : " + activityIdStr);

                            Long activityId = null;
                            try {
                                activityId = Long.parseLong(activityIdStr);
                            } catch (NumberFormatException e) {
                                System.err.println(">>> ID d'activité invalide : " + activityIdStr);
                            }

                            int duration = 0;
                            Long subjectId = null;
                            Long groupId = null;
                            Long teacherId = null;
                            Long classroomId = null;

                            // Récupérer les détails de l'activité à partir de la base de données
                            if (activityId != null) {
                                Activity activity = activityRepository.findById(activityId).orElse(null);
                                if (activity != null) {
                                    duration = activity.getDuration();

                                    System.out.println(">>> Activity found: " + activity.getId());
                                    if (activity.getClassgroup() != null) {
                                        groupId = activity.getClassgroup().getId();
                                        System.out.println(">>> Classgroup ID: " + groupId);
                                    } else {
                                        System.err.println(">>> Classgroup is null for activity ID " + activityId);
                                    }

                                    if (activity.getSubject() != null) {
                                        subjectId = activity.getSubject().getId();
                                    } else {
                                        System.err.println(">>> Subject is null for activity ID " + activityId);
                                    }

                                    if (activity.getTeacher() != null) {
                                        teacherId = activity.getTeacher().getId();
                                    } else {
                                        System.err.println(">>> Teacher is null for activity ID " + activityId);
                                    }

                                    System.out.println(">>> Activité récupérée : " + activity);
                                } else {
                                    System.err.println(">>> Activité non trouvée pour l'ID : " + activityId);
                                }
                            }

                            // Récupération de la salle (Classroom)
                            NodeList roomList = hourElement.getElementsByTagName("Room");
                            for (int m = 0; m < roomList.getLength(); m++) {
                                Element roomElement = (Element) roomList.item(m);
                                String roomName = roomElement.getAttribute("name");
                                System.out.println(">>> Traitement de la salle : " + roomName);
                                Classroom room = classroomRepository.findByClassname(roomName);
                                if (room != null) {
                                    classroomId = room.getId();
                                    System.out.println(">>> Salle récupérée : " + room);
                                } else {
                                    System.err.println(">>> Salle non trouvée pour : " + roomName);
                                }
                            }

                            // Création de l'événement et ajout à la liste
                            PreEventGrp event = new PreEventGrp(
                                    groupeName, dayName, hourName,
                                    activityId, duration, subjectId, groupId, teacherId, classroomId
                            );
                            events.add(event);
                            System.out.println(">>> Événement ajouté : " + event);
                        }
                    }
                }
            }
        }

        System.out.println(">>> Nombre d'événements extraits : " + events.size());
        return events;
    }
}
