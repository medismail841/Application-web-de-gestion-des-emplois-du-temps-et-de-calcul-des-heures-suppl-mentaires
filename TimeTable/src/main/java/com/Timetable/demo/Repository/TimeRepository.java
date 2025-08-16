package com.Timetable.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.Timetable.demo.Model.Time;

public interface TimeRepository extends JpaRepository <Time , Long> {

}
