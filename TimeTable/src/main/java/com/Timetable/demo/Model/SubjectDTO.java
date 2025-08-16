package com.Timetable.demo.Model;

import com.Timetable.demo.Model.Studyplan;

public class SubjectDTO {
    private String subjectName;
    private int hourlyLoad;
    private String classroomType;
    private Long studyplanId;

    
    private Double grpcoursassignees;
    private Double grptdassignees;
    private Double grptpassignees;
    // Getters and setters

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

    public Long getStudyplanId() {
        return studyplanId;
    }

    public void setStudyplanId(Long studyplanId) {
        this.studyplanId = studyplanId;
    }

	public Double getGrpcoursassignees() {
		return grpcoursassignees;
	}

	public void setGrpcoursassignees(Double grpcoursassignees) {
		this.grpcoursassignees = grpcoursassignees;
	}

	public Double getGrptdassignees() {
		return grptdassignees;
	}

	public void setGrptdassignees(Double grptdassignees) {
		this.grptdassignees = grptdassignees;
	}

	public Double getGrptpassignees() {
		return grptpassignees;
	}

	public void setGrptpassignees(Double grptpassignees) {
		this.grptpassignees = grptpassignees;
	}
    
    
}
