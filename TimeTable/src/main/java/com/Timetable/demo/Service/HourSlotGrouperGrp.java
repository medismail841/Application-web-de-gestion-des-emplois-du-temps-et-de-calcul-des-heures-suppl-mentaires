package com.Timetable.demo.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.PreEventGrp;
import com.Timetable.demo.Model.SimpleEventGrp;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.ClassgroupsRepository;
import com.Timetable.demo.Repository.ClassroomRepository;
import com.Timetable.demo.Repository.SimpleEventGrpRepository;
import com.Timetable.demo.Repository.SubjectRepository;
import com.Timetable.demo.Repository.TeacherRepository;

@Service
public class HourSlotGrouperGrp {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassgroupsRepository groupRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    @Autowired
    private SimpleEventGrpRepository simpleEventGrpRepository;
    
    

    public void groupAndSaveEvents(List<PreEventGrp> preEvents) {
        System.out.println(">>> groupAndSaveEvents appelée !");
        System.out.println(">>> Nombre d’événements reçus : " + (preEvents != null ? preEvents.size() : 0));

        if (preEvents == null || preEvents.isEmpty()) {
            System.out.println(">>> AUCUN événement à traiter !");
            return;
        }

        List<SimpleEventGrp> simpleEvents = groupAllEvents(preEvents);

        System.out.println(">>> Nombre d’événements groupés à sauvegarder : " + simpleEvents.size());

        for (SimpleEventGrp e : simpleEvents) {
            System.out.println(">>> Sauvegarde : " + e.getTitle() + " de " + e.getStart() + " à " + e.getEnd());
        }

        simpleEventGrpRepository.saveAll(simpleEvents);
        System.out.println(">>> Sauvegarde terminée.");
    }

    public List<SimpleEventGrp> groupAllEvents(List<PreEventGrp> events) {
        System.out.println(">>> Début regroupement logique...");
        System.out.println(">>> Nombre d’entrées à regrouper : " + events.size());

        List<SimpleEventGrp> groupedEvents = new ArrayList<>();
        Map<String, List<PreEventGrp>> groups = new HashMap<>();

        for (PreEventGrp event : events) {
            String key = event.getDayName() + "|" + event.getActivityId() + "|" +
                         event.getGroupId() + "|" + event.getSubjectId() + "|" +
                         event.getTeacherId() + "|" + event.getClassroomId();
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(event);
        }

        System.out.println(">>> Nombre de groupes créés : " + groups.size());

        for (List<PreEventGrp> group : groups.values()) {
            PreEventGrp first = Collections.min(group, Comparator.comparing(PreEventGrp::getHourName));
            PreEventGrp last = Collections.max(group, Comparator.comparing(PreEventGrp::getHourName));
            groupedEvents.add(createSimpleEvent(first, last));
        }

        return groupedEvents;
    }

    private SimpleEventGrp createSimpleEvent(PreEventGrp startEvent, PreEventGrp endEvent) {
        // Logs pour débogage
        System.out.println(">>> GROUP ID = " + startEvent.getGroupId());
        System.out.println(">>> CLASSROOM ID = " + startEvent.getClassroomId());
        System.out.println(">>> SUBJECT ID = " + startEvent.getSubjectId());
        System.out.println(">>> TEACHER ID = " + startEvent.getTeacherId());

        String day = convertDayNameToDate(startEvent.getDayName());
        String startHourStr = parseStartHour(startEvent.getHourName());
        String endHourStr = increaseHour(endEvent.getHourName(), endEvent.getDuration());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        String startStr = day + " " + startHourStr;
        String endStr = day + " " + endHourStr;

        LocalDateTime start = LocalDateTime.parse(startStr, formatter);
        LocalDateTime end = LocalDateTime.parse(endStr, formatter);

        Teacher teacher = null;
        String teacherName = "Unknown";
        Long teacherId = startEvent.getTeacherId();
        if (teacherId != null) {
            teacher = teacherRepository.findById(teacherId).orElse(null);
            if (teacher != null) {
                teacherName = teacher.getFirstName();
            } else {
                System.err.println(">>> Teacher non trouvé pour ID: " + teacherId);
            }
        }

        Subject subject = null;
        String subjectName = "Unknown";
        Long subjectId = startEvent.getSubjectId();
        if (subjectId != null) {
            subject = subjectRepository.findById(subjectId).orElse(null);
            if (subject != null) {
                subjectName = subject.getSubjectName();
            } else {
                System.err.println(">>> Subject non trouvé pour ID: " + subjectId);
            }
        }

        Classgroup group = null;
        String groupName = startEvent.getGroupeName();
        Long groupId = startEvent.getGroupId();
        if (groupId != null) {
            group = groupRepository.findById(groupId).orElse(null);
            if (group == null) {
                System.err.println(">>> Classgroup non trouvé pour ID: " + groupId);
            }
        } else {
            System.err.println(">>> GroupId est null dans startEvent");
        }

        Classroom classroom = null;
        String classroomName = "Unknown";
        Long classroomId = startEvent.getClassroomId();
        if (classroomId != null) {
            classroom = classroomRepository.findById(classroomId).orElse(null);
            if (classroom != null) {
                classroomName = classroom.getClassname();
            } else {
                System.err.println(">>> Classroom non trouvé pour ID: " + classroomId);
            }
        }

        String title = teacherName + ", " + subjectName + ", " + groupName + ", " + classroomName;

        return new SimpleEventGrp(start, end, title, subject, teacher, group, classroom);
    }


    private String parseStartHour(String hour) {
        int h;
        if (hour.contains("-")) {
            // ex: "9-10" → "9"
            String part = hour.split("-")[0].trim();
            h = Integer.parseInt(part);
        } else if (hour.contains(":")) {
            // ex: "09:00"
            h = Integer.parseInt(hour.split(":")[0].trim());
        } else {
            // ex: "9"
            h = Integer.parseInt(hour.trim());
        }
        return String.format("%02d:00", h);
    }

    private String increaseHour(String hour, int duration) {
        int h;
        if (hour.contains("-")) {
            // ex: "9-10" → "10"
            String part = hour.split("-")[1].trim();
            h = Integer.parseInt(part);
        } else if (hour.contains(":")) {
            h = Integer.parseInt(hour.split(":")[0].trim());
            h += duration;
        } else {
            h = Integer.parseInt(hour.trim());
            h += duration;
        }
        return String.format("%02d:00", h);
    }


    private String convertDayNameToDate(String dayName) {
        DayOfWeek targetDay = DayOfWeek.valueOf(dayName.toUpperCase());
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.with(TemporalAdjusters.nextOrSame(targetDay));
        return targetDate.toString();
    }
}
