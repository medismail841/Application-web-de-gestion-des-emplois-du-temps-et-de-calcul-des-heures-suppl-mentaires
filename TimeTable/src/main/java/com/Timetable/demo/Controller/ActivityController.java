package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Activity;
import com.Timetable.demo.Model.Classgroup;
import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.ActivityRepository;
import com.Timetable.demo.exception.ResourceNotFound;


@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class ActivityController {
	
	@Autowired
    private ActivityRepository activityRepository;
	
	@GetMapping("/activities")
    public List<Activity> getAllactivities() {
        return activityRepository.findAll();
    }
	@PostMapping("/activities")
    public Activity createactivities(@RequestBody Activity activity) {
        return activityRepository.save(activity);
    } 
	@GetMapping("/activities/{id}")
    public Activity getActivityById(@PathVariable Long id) {
        return activityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("block not found with ID: " + id));
    }
	@PutMapping("/activities/{id}")
    public ResponseEntity<Activity> updateActivity(@PathVariable Long id, @RequestBody Activity updatedActivity) {
        Optional<Activity> activityOptional = activityRepository.findById(id);
        if (!activityOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        updatedActivity.setId(id); // Ensure the ID matches
        Activity savedActivity = activityRepository.save(updatedActivity);
        return ResponseEntity.ok(savedActivity);
    }
	@DeleteMapping("/activities/{id}")
    public ResponseEntity<Void> deleteActivity(@PathVariable Long id) {
        Optional<Activity> activityOptional = activityRepository.findById(id);
        if (!activityOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        activityRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
	@GetMapping("/activities/{id}/teacher")
	public Teacher getActivityTeacher(@PathVariable Long id) {
	    Activity activity = activityRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFound("Activity not found with ID: " + id));
	    return activity.getTeacher();
	}
	@GetMapping("/activities/{id}/subject")
	public Subject getActivitySubject(@PathVariable Long id) {
	    Activity activity = activityRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFound("Activity not found with ID: " + id));
	    return activity.getSubject();
	}
	@GetMapping("/activities/{id}/classgroup")
	public Classgroup getActivityClassgroup(@PathVariable Long id) {
	    Activity activity = activityRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFound("Activity not found with ID: " + id));
	    return activity.getClassgroup();
	}

}


