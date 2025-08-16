package com.Timetable.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Timetable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "Institution Name")
    private String institutionname;
    
    @Column(name = "Comments")
    private String comments;
    
    @Column(name = "Subject")
    private String subject;
    
    @Column(name = "Teacher Name")
    private String teacherName;
    
    @Column(name = "Class Name")
    private String className;
    
    @Column(name = "Activity")
    private String activity;
    
    @Column(name = "Days")
    private String days;
    
    @Column(name = "Hours")
    private String hours;
    
    
    public Timetable() {
        
    }


	public Timetable(String institutionname, String comments, String subject, String teacherName, String className,
			String activity, String days, String hours) {
		super();
		this.institutionname = institutionname;
		this.comments = comments;
		this.subject = subject;
		this.teacherName = teacherName;
		this.className = className;
		this.activity = activity;
		this.days = days;
		this.hours = hours;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getInstitutionname() {
		return institutionname;
	}


	public void setInstitutionname(String institutionname) {
		this.institutionname = institutionname;
	}


	public String getComments() {
		return comments;
	}


	public void setComments(String comments) {
		this.comments = comments;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	public String getTeacherName() {
		return teacherName;
	}


	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}


	public String getClassName() {
		return className;
	}


	public void setClassName(String className) {
		this.className = className;
	}


	public String getActivity() {
		return activity;
	}


	public void setActivity(String activity) {
		this.activity = activity;
	}


	public String getDays() {
		return days;
	}


	public void setDays(String days) {
		this.days = days;
	}


	public String getHours() {
		return hours;
	}


	public void setHours(String hours) {
		this.hours = hours;
	}
    
    
    
    
}