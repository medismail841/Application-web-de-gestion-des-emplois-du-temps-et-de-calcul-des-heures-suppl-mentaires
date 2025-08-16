package com.Timetable.demo.Model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Studyplan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "Studyplanname")
    private String studyplanname;
    
    @ManyToOne
    @JoinColumn(name = "classyear_id")
    
    private Classyear classyear;
    
    @OneToMany(mappedBy = "studyplan", cascade = CascadeType.ALL, orphanRemoval = true)
    
    private List<Subject> subjects = new ArrayList<>();
    
    public Studyplan() {
        
    }
    
    
    
    public Studyplan(String studyplanname, Classyear classyear,
			List<Subject> subjects) {
		super();
		this.studyplanname = studyplanname;
		this.classyear = classyear;
		this.subjects = subjects;
	}



	// Getters and Setters
    
    public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getStudyplanname() {
		return studyplanname;
	}


	public void setStudyplanname(String studyplanname) {
		this.studyplanname = studyplanname;
	}





	public Classyear getClassyear() {
		return classyear;
	}


	public void setClassyear(Classyear classyear) {
		this.classyear = classyear;
	}


	public List<Subject> getSubjects() {
		return subjects;
	}


	public void setSubjects(List<Subject> subjects) {
		this.subjects = subjects;
	}


	public void addSubject(Subject subject) {
        subjects.add(subject);
        subject.setStudyplan(this);
    }
}
