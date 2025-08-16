package com.Timetable.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Institut;

public interface InstitutRepository extends JpaRepository<Institut, Long> {}
