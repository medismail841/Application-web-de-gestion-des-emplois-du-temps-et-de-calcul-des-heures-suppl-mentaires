package com.Timetable.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Availability;

public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
	
	List<Availability> findByTeacherId(Long teacherId);
}
