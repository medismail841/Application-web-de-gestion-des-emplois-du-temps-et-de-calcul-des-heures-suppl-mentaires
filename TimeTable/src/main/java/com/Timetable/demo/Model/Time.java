package com.Timetable.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table
public class Time {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	 
	@Column(name = "Timename")
	private String timename;
	
	@ElementCollection
	@Column(name = "Timeslots")
	private List<String> timeslots;
	@ElementCollection
	@Column(name = "Breakslots")
	private List<String> breakslots;

	public Time() {
	}

	public Time(String timename, List<String> timeslots,List<String> breakslots) {
		this.timename = timename;
		this.timeslots = timeslots;
		this.breakslots = breakslots;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTimename() {
		return timename;
	}

	public void setTimename(String timename) {
		this.timename = timename;
	}

	public List<String> getTimeslots() {
		return timeslots;
	}

	public void setTimeslots(List<String> timeslots) {
		this.timeslots = timeslots;
	}
	public List<String> getBreakslots() {
		return breakslots;
	}

	public void setBreakslots(List<String> breakslots) {
		this.breakslots = breakslots;
	}
}
