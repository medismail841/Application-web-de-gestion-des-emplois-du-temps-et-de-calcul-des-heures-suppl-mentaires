package com.Timetable.demo.Controller;

import com.Timetable.demo.Model.Availability;
import com.Timetable.demo.Repository.AvailabilityRepository;
import com.Timetable.demo.exception.ResourceNotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class AvailabilityController {

    @Autowired
    private AvailabilityRepository availabilityRepository;

    @GetMapping("/availabilities")
    public List<Availability> getAllAvailabilities() {
        return availabilityRepository.findAll();
    }

    @PostMapping("/availabilities")
    public Availability addAvailability(@RequestBody Availability availability) {
        // Check for existing availability for the given teacher
        List<Availability> existingAvailabilities = availabilityRepository.findByTeacherId(availability.getTeacher().getId());

        // Delete existing availabilities if found
        if (!existingAvailabilities.isEmpty()) {
            availabilityRepository.deleteAll(existingAvailabilities);
        }

        // Save and return the new availability
        return availabilityRepository.save(availability);
    }

    @DeleteMapping("/availabilities/{id}")
    public ResponseEntity<Map<String, Boolean>> deleteAvailability(@PathVariable Long id) {
        Availability availability = availabilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Availability not found with ID: " + id));

        availabilityRepository.delete(availability);
        
        Map<String, Boolean> response = new HashMap<>();
        response.put("deleted", Boolean.TRUE);
        return ResponseEntity.ok(response);
    }
}
