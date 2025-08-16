package com.Timetable.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "schedule")
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int numberOfWeeks;
    private int tpDuration;
    private int tdDuration;
    private int courseDuration;
    private int semester;
    
//    private int volumeHoraireCours;
//    private int volumeHoraireTd;
//    private int volumeHoraireTp;

    // + leurs getters et setters

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

	public Long getId() {
		return id;
	}

//	public int getVolumeHoraireCours() {
//		return volumeHoraireCours;
//	}
//
//	public void setVolumeHoraireCours(int volumeHoraireCours) {
//		this.volumeHoraireCours = volumeHoraireCours;
//	}
//
//	public int getVolumeHoraireTd() {
//		return volumeHoraireTd;
//	}
//
//	public void setVolumeHoraireTd(int volumeHoraireTd) {
//		this.volumeHoraireTd = volumeHoraireTd;
//	}
//
//	public int getVolumeHoraireTp() {
//		return volumeHoraireTp;
//	}
//
//	public void setVolumeHoraireTp(int volumeHoraireTp) {
//		this.volumeHoraireTp = volumeHoraireTp;
//	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getNumberOfWeeks() {
		return numberOfWeeks;
	}

	public void setNumberOfWeeks(int numberOfWeeks) {
		this.numberOfWeeks = numberOfWeeks;
	}

	public int getTpDuration() {
		return tpDuration;
	}

	public void setTpDuration(int tpDuration) {
		this.tpDuration = tpDuration;
	}

	public int getTdDuration() {
		return tdDuration;
	}

	public void setTdDuration(int tdDuration) {
		this.tdDuration = tdDuration;
	}

	public int getCourseDuration() {
		return courseDuration;
	}

	public void setCourseDuration(int courseDuration) {
		this.courseDuration = courseDuration;
	}

	public int getSemester() {
		return semester;
	}

	public void setSemester(int semester) {
		this.semester = semester;
	}

	public Subject getSubject() {
		return subject;
	}

	public void setSubject(Subject subject) {
		this.subject = subject;
	}

	public Schedule(Long id, int numberOfWeeks, int tpDuration, int tdDuration, int courseDuration, int semester,
			Subject subject) {
		super();
		this.id = id;
		this.numberOfWeeks = numberOfWeeks;
		this.tpDuration = tpDuration;
		this.tdDuration = tdDuration;
		this.courseDuration = courseDuration;
		this.semester = semester;
		this.subject = subject;
	}

    // Getters et setters
}
