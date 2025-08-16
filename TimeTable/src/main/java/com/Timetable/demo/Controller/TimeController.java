package com.Timetable.demo.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Model.Time;
import com.Timetable.demo.Repository.TimeRepository;
import com.Timetable.demo.exception.ResourceNotFound;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class TimeController {
	
	@Autowired
    private TimeRepository timeRepository;
    
	 @GetMapping("/time")
	    public List<Time> getAlltimings() {
	        return timeRepository.findAll();
	    }
	 
	 @PostMapping("/time")
	    public Time createTime(@RequestBody Time time) {
	        List<Time> times = timeRepository.findAll();
	        if (times.isEmpty()) {
	            return timeRepository.save(time);
	        } else {
	            throw new IllegalStateException("Only one Time entry is allowed.");
	        }
	    }
	 @GetMapping("/time/{id}")
	    public Time getTimeById(@PathVariable Long id) {
	        return timeRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFound("Time not found with ID: " + id));
	    }
	 
	 @DeleteMapping("/time/{id}")
	    public Map<String, Boolean> deleteTime(@PathVariable Long id) {
	        Time time = timeRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFound("Time not found with ID: " + id));

	        timeRepository.delete(time);

	        Map<String, Boolean> response = new HashMap<>();
	        response.put("deleted", Boolean.TRUE);
	        return response;
	    }
	 @PutMapping("/time/{id}")
	    public Time updateTime(@PathVariable Long id, @RequestBody Time timeDetails) {
	        Time time = timeRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFound("Time not found with ID: " + id));

	        time.setTimename(timeDetails.getTimename());
	        time.setTimeslots(timeDetails.getTimeslots());
	        time.setBreakslots(timeDetails.getBreakslots());

	        return timeRepository.save(time);
	    }

}
