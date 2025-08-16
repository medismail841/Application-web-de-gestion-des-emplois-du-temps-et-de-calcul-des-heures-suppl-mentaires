package com.Timetable.demo.Model;

public class PreEvent {
    private String teacherName;
    private String dayName;
    private String hourName;
    private Long activityId;
    private int duration;
    private Long subjectId;
    private Long groupId;
    private Long teacherId;
    private Long classroomId;

    // Constructeur
    public PreEvent(String teacherName, String dayName, String hourName,
                    Long activityId, int duration, Long subjectId,
                    Long groupId, Long teacherId, Long classroomId) {
        this.teacherName = teacherName;
        this.dayName = dayName;
        this.hourName = hourName;
        this.activityId = activityId;
        this.duration = duration;
        this.subjectId = subjectId;
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.classroomId = classroomId;
    }

    // Getters et Setters
    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getDayName() {
        return dayName;
    }

    public void setDayName(String dayName) {
        this.dayName = dayName;
    }

    public String getHourName() {
        return hourName;
    }

    public void setHourName(String hourName) {
        this.hourName = hourName;
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(Long classroomId) {
        this.classroomId = classroomId;
    }

    // toString pour faciliter l'affichage (optionnel)
    @Override
    public String toString() {
        return "PreEvent{" +
                "teacherName='" + teacherName + '\'' +
                ", dayName='" + dayName + '\'' +
                ", hourName='" + hourName + '\'' +
                ", activityId=" + activityId +
                ", duration=" + duration +
                ", subjectId=" + subjectId +
                ", groupId=" + groupId +
                ", teacherId=" + teacherId +
                ", classroomId=" + classroomId +
                '}';
    }
}
