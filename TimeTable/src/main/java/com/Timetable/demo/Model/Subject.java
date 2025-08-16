package com.Timetable.demo.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "subject")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(name = "grpcoursassignees")
    private Double  grpcoursassignees;

    @Column(name = "grptdassignees")
    private Double  grptdassignees;

    @Column(name = "grptpassignees")
    private Double  grptpassignees;
  
    
    @Column(name = "SubjectName")
    private String subjectName;

    @Column(name = "HourlyLoad")
    private int hourlyLoad;

 // tu n'as pas de :
    @Column(name = "ClassroomType")
    private String classroomType;
    
    @ManyToOne
    @JoinColumn(name = "studyplan_id")
    @JsonIgnoreProperties("subjects")
    private Studyplan studyplan;

    @ManyToMany
    @JoinTable(
        name = "subject_classroom",
        joinColumns = @JoinColumn(name = "subject_id"),
        inverseJoinColumns = @JoinColumn(name = "classroom_id")
    )
    private List<Classroom> classrooms = new ArrayList<>();

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Activity> activities = new ArrayList<>();

    // Dans Subject
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
   // @JsonManagedReference("subject-schedule")
    @JsonIgnore
    private List<SubjectSchedule> subjectSchedules = new ArrayList<>();
     
    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SubjectProfAssignment> profAssignments = new ArrayList<>();
    // === Constructeurs === 

    public Subject() {}

    public Subject(String subjectName, int hourlyLoad,  String classroomType, Studyplan studyplan) {
        this.subjectName = subjectName;
        this.hourlyLoad = hourlyLoad;
        this.studyplan = studyplan;
        this.classroomType = classroomType;

    }

    // === Getters et Setters ===
    public List<SubjectProfAssignment> getProfAssignments() {
        return profAssignments;
    }

    public void setProfAssignments(List<SubjectProfAssignment> profAssignments) {
        this.profAssignments = profAssignments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

   

    public String getClassroomType() {
        return classroomType;
    }

    public void setClassroomType(String classroomType) {
        this.classroomType = classroomType;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getHourlyLoad() {
        return hourlyLoad;
    }

    public void setHourlyLoad(int hourlyLoad) {
        this.hourlyLoad = hourlyLoad;
    }



    public Studyplan getStudyplan() {
        return studyplan;
    }

    public void setStudyplan(Studyplan studyplan) {
        this.studyplan = studyplan;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    public List<SubjectSchedule> getSubjectSchedules() {
        return subjectSchedules;
    }

    public void setSubjectSchedules(List<SubjectSchedule> subjectSchedules) {
        this.subjectSchedules = subjectSchedules;
    }
    
    public Double getGrpcoursassignees() {
       return grpcoursassignees;
    }

    public void setGrpcoursassignees(Double  grpcoursassignees) {
        this.grpcoursassignees = grpcoursassignees;
    }

    public Double getGrptdassignees() {
        return grptdassignees;
    }

    public void setGrptdassignees(Double  grptdassignees) {
        this.grptdassignees = grptdassignees;
    }

    public Double getGrptpassignees() {
      return grptpassignees;
    }

    public void setGrptpassignees(Double  grptpassignees) {
        this.grptpassignees = grptpassignees;   }


    // === Méthode toString ===

    @Override
    public String toString() {
        return "Subject{" +
                "id=" + id +
                ", subjectName='" + subjectName + '\'' +
                ", hourlyLoad=" + hourlyLoad +
                '}';
    }
}
