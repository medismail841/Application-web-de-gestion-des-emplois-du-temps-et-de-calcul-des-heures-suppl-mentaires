package com.Timetable.demo.Repository;

import com.Timetable.demo.Model.Annex1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Annex1Repository extends JpaRepository<Annex1, Long> {
    // Vous pouvez ajouter des méthodes personnalisées ici si nécessaire
}
