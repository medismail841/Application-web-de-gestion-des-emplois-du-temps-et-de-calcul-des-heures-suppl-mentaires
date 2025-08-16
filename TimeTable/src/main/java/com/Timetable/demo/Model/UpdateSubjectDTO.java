package com.Timetable.demo.Model;

public class UpdateSubjectDTO {

    private Long id;
    private String subjectName;
    private int hourlyLoad;
    private String classroomType;
    private Studyplan studyplan;  // Objet complet envoyé depuis le front

    // Getters et Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getClassroomType() {
        return classroomType;
    }

    public void setClassroomType(String classroomType) {
        this.classroomType = classroomType;
    }

    public Studyplan getStudyplan() {
        return studyplan;
    }

    public void setStudyplan(Studyplan studyplan) {
        this.studyplan = studyplan;
    }
}
