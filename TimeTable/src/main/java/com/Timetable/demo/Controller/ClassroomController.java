package com.Timetable.demo.Controller;

import java.util.List;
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

import com.Timetable.demo.Model.Classroom;
import com.Timetable.demo.Model.Teacher;
import com.Timetable.demo.Repository.ClassroomRepository;
import com.Timetable.demo.exception.ResourceNotFound;
import com.Timetable.demo.Model.Block; // Import Block model
import com.Timetable.demo.Repository.BlockRepository; // Import Block repository

@RestController
@RequestMapping("/api/v1")
@CrossOrigin("*")
public class ClassroomController {

    @Autowired
    private ClassroomRepository classroomRepository;

    @Autowired // Autowire BlockRepository
    private BlockRepository blockRepository;
    
    // Get all classrooms with their associated blocks
    @GetMapping("/classrooms")
    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }
    
    // Create classroom with associated block
    @PostMapping("/classrooms")
    public Classroom createClassroom(@RequestBody Classroom classroom) {
        // Check if block ID is provided in the request
        if(classroom.getBlock() != null && classroom.getBlock().getId() != null) {
            // Find the block by ID from the database
            Block block = blockRepository.findById(classroom.getBlock().getId()).orElse(null);
            // Set the block for the classroom
            classroom.setBlock(block);
        }
        return classroomRepository.save(classroom);
    }
    @GetMapping("/classrooms/{id}")
    public Classroom getClassroomById(@PathVariable Long id) {
        return classroomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("classroom not found with ID: " + id));
    }
    @PutMapping("/classrooms/{id}")
    public Classroom updateClassroom(@PathVariable Long id, @RequestBody Classroom classroomDetails) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Classroom not found with ID: " + id));

        classroom.setClassname(classroomDetails.getClassname());
        classroom.setType(classroomDetails.getType()); // Update classroom type
        classroom.setCapacity(classroomDetails.getCapacity()); // Update classroom capacity
        // Update other properties as needed
        if (classroomDetails.getBlock() != null && classroomDetails.getBlock().getId() != null) {
            Block block = blockRepository.findById(classroomDetails.getBlock().getId()).orElse(null);
            classroom.setBlock(block);
        }

        return classroomRepository.save(classroom);
    }
    @DeleteMapping("/classrooms/{id}")
    public String deleteClassroom(@PathVariable Long id) {
        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Classroom not found with ID: " + id));
        classroomRepository.delete(classroom);
        return "Classroom deleted successfully";
    }
    
    

}
