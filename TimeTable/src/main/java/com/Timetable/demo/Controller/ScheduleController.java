package com.Timetable.demo.Controller;

import java.util.List;
import java.util.Optional;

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

import com.Timetable.demo.Model.Schedule;
import com.Timetable.demo.Repository.ScheduleRepository;

@RestController
@RequestMapping("/api/schedules")
@CrossOrigin
public class ScheduleController {

    @Autowired
    private ScheduleRepository repository;

    // CREATE
    @PostMapping
    public Schedule createSchedule(@RequestBody Schedule schedule) {
        return repository.save(schedule);
    }

    // READ ALL
    @GetMapping
    public List<Schedule> getAllSchedules() {
        return repository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Schedule getScheduleById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // READ BY SUBJECT ID
    @GetMapping("/subject/{subjectId}")
    public List<Schedule> getBySubjectId(@PathVariable Long subjectId) {
        return repository.findBySubjectId(subjectId);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Schedule updateSchedule(@PathVariable Long id, @RequestBody Schedule updatedSchedule) {
        Optional<Schedule> optionalSchedule = repository.findById(id);
        if (optionalSchedule.isPresent()) {
            Schedule schedule = optionalSchedule.get();
            schedule.setNumberOfWeeks(updatedSchedule.getNumberOfWeeks());
            schedule.setTpDuration(updatedSchedule.getTpDuration());
            schedule.setTdDuration(updatedSchedule.getTdDuration());
            schedule.setCourseDuration(updatedSchedule.getCourseDuration());
            schedule.setSemester(updatedSchedule.getSemester());
            schedule.setSubject(updatedSchedule.getSubject());
            return repository.save(schedule);
        } else {
            return null;
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteSchedule(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
