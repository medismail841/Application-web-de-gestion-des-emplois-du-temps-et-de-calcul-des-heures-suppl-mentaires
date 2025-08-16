package com.Timetable.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Timetable.demo.Model.Timetable;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire

}
