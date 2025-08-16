package com.Timetable.demo.Model;

import jakarta.persistence.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "availability")
public class Availability {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection
    @CollectionTable(name = "availability_mapping", joinColumns = @JoinColumn(name = "availability_id"))
    @MapKeyColumn(name = "day")
    @Column(name = "hours")
    private Map<String, List<String>> availabilityMap; // Map to store availability for each day

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    public Availability() {
        this.availabilityMap = new HashMap<>();
    }

    public Availability(Map<String, List<String>> availabilityMap, Teacher teacher) {
        super();
        this.availabilityMap = availabilityMap;
        this.teacher = teacher;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Map<String, List<String>> getAvailabilityMap() {
        return availabilityMap;
    }

    public void setAvailabilityMap(Map<String, List<String>> availabilityMap) {
        this.availabilityMap = availabilityMap;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
    public Map<String, List<String>> getDayHourMap() {
        return getAvailabilityMap();
    }
}
