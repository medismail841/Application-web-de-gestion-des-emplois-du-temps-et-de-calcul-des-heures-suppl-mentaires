
package com.Timetable.demo.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.PreEvent;
import com.Timetable.demo.Model.SimpleEvent;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.ClassgroupsRepository;
import com.Timetable.demo.Repository.ClassroomRepository;
import com.Timetable.demo.Repository.SimpleEventRepository;
import com.Timetable.demo.Repository.SubjectRepository;
import com.Timetable.demo.Repository.TeacherRepository;

@Service
public class HourSlotGrouper {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassgroupsRepository groupRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private SimpleEventRepository simpleEventRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    // Méthode principale pour regrouper et sauvegarder
    public void groupAndSaveEvents(List<PreEvent> preEvents) {
        List<SimpleEvent> simpleEvents = groupAllEvents(preEvents);
        simpleEventRepository.saveAll(simpleEvents);
    }

    // Nouvelle méthode qui fusionne par (jour, prof, activité, groupe, matière, salle)
    public List<SimpleEvent> groupAllEvents(List<PreEvent> events) {
        List<SimpleEvent> groupedEvents = new ArrayList<>();
        Map<String, List<PreEvent>> groups = new HashMap<>();

        for (PreEvent event : events) {
            String key = event.getDayName() + "|" + event.getTeacherName() + "|" + event.getActivityId() + "|" +
                         event.getGroupId() + "|" + event.getSubjectId() + "|" + event.getClassroomId();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(event);
        }

        for (List<PreEvent> group : groups.values()) {
            PreEvent first = Collections.min(group, (e1, e2) -> e1.getHourName().compareTo(e2.getHourName()));
            PreEvent last = Collections.max(group, (e1, e2) -> e1.getHourName().compareTo(e2.getHourName()));
            groupedEvents.add(createSimpleEvent(first, last));
        }

        return groupedEvents;
    }

    private SimpleEvent createSimpleEvent(PreEvent startEvent, PreEvent endEvent) {
        String day = convertDayNameToDate(startEvent.getDayName());
        String startHourStr = startEvent.getHourName();
        String endHourStr = increaseHour(endEvent.getHourName());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        String startStr = day + " " + startHourStr;
        String endStr = day + " " + endHourStr;

        LocalDateTime start = LocalDateTime.parse(startStr, formatter);
        LocalDateTime end = LocalDateTime.parse(endStr, formatter);

     // Initialiser les noms par défaut
        String teacherName = "Unknown Teacher";
        String groupName = "Unknown Group";
        String subjectName = "Unknown Subject";
        String classroomName = "Unknown Classroom";

        // Récupérer l'enseignant
        Long teacherId = startEvent.getTeacherId();
        Teacher teacher = null;
        if (teacherId != null) {
            teacher = teacherRepository.findById(teacherId).orElse(null);
            if (teacher != null) {
                teacherName = teacher.getFirstName();
            }
        }

        // Récupérer le groupe
        Long groupId = startEvent.getGroupId();
        Classgroup group = null;
        if (groupId != null) {
            group = groupRepository.findById(groupId).orElse(null);
            if (group != null) {
                groupName = group.getGroupname();
            }
        }

        // Récupérer la matière
        Long subjectId = startEvent.getSubjectId();
        Subject subject = null;
        if (subjectId != null) {
            subject = subjectRepository.findById(subjectId).orElse(null);
            if (subject != null) {
                subjectName = subject.getSubjectName();
            }
        }

        // Récupérer la salle
        Long classroomId = startEvent.getClassroomId();
        Classroom classroom = null;
        if (classroomId != null) {
            classroom = classroomRepository.findById(classroomId).orElse(null);
            if (classroom != null) {
                classroomName = classroom.getClassname();
            }
        }

        // Construire le titre
        String title = teacherName + ", " + subjectName + ", " + groupName + ", " + classroomName;

        // Créer et retourner le SimpleEvent
        return new SimpleEvent(start, end, title, subject, teacher, group, classroom);
    }


    private String increaseHour(String hour) {
        int h = Integer.parseInt(hour.split(":")[0]);
        return String.format("%02d:00", h + 1);
    }

    private String convertDayNameToDate(String dayName) {
        DayOfWeek targetDay = DayOfWeek.valueOf(dayName.toUpperCase());
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.with(TemporalAdjusters.nextOrSame(targetDay));
        return targetDate.toString();
    }
}
