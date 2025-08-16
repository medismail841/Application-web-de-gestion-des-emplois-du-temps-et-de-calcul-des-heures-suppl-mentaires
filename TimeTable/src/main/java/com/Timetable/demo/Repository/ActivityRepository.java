package com.Timetable.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Activity;


public interface ActivityRepository extends JpaRepository <Activity , Long> {

}
