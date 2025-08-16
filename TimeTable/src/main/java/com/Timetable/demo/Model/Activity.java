package com.Timetable.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Activity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "teacher_id") 
	private Teacher teacher;

	@ManyToOne
	@JoinColumn(name = "classgroup_id") 
	private Classgroup classgroup;

	@ManyToOne
	@JoinColumn(name = "subject_id") 
	private Subject subject;

	
	
	    
	@Column(name = "duration")
	private int duration;

	public Activity() {
	}

	public Activity(Teacher teacher, Classgroup classgroup, Subject subject, int duration) {
		super();
		this.teacher = teacher;
		this.classgroup = classgroup;
		this.subject = subject;
		
		this.duration = duration;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}
 

	public int getDuration() {
		return duration; 
	}
 
	public void setDuration(int duration) {
		this.duration = duration;
	}
}
