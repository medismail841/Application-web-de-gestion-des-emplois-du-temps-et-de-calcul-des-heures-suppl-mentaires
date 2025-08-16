package com.Timetable.demo.Model;


import java.time.Duration;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class SimpleEventGrp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime start;
    private LocalDateTime end;
    private String title;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "classgroup_id")
    private Classgroup classgroup;

    @ManyToOne
    @JoinColumn(name = "classroom_id")
    private Classroom classroom;

    public SimpleEventGrp() {
    }

    public SimpleEventGrp(LocalDateTime start, LocalDateTime end, String title,
                       Subject subject, Teacher teacher, Classgroup classgroup, Classroom classroom) {
        this.start = start;
        this.end = end;
        this.title = title;
        this.subject = subject;
        this.teacher = teacher;
        this.classgroup = classgroup;
        this.classroom = classroom;
    }

    // Getters et Setters

    public Long getId() {
        return id;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public void setEnd(LocalDateTime end) {
        this.end = end;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Classgroup getClassgroup() {
        return classgroup;
    }

    public void setClassgroup(Classgroup classgroup) {
        this.classgroup = classgroup;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }
    
    // Méthode pour calculer la durée de l'événement en heures
    public long getEventDurationInHours() {
        if (start != null && end != null) {
            Duration duration = Duration.between(start, end);
            return duration.toHours();  // Retourne la durée en heures
        }
        return 0;
    }
}

