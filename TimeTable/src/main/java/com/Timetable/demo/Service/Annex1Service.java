package com.Timetable.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Timetable.demo.Model.Annex1;
import com.Timetable.demo.Repository.Annex1Repository;

@Service
public class Annex1Service {

    @Autowired
    private Annex1Repository annex1Repository;

    public Annex1 saveAnnex1(Annex1 annex1) {
        // Calcul des capacités
        if (annex1.getNbrgrpCours() != 0) {
            annex1.setCapaciteCours(annex1.getNombreEtudiants() / annex1.getNbrgrpCours());
        } else {
            annex1.setCapaciteCours(0);
        }

        if (annex1.getNbrgrpTd() != 0) {
            annex1.setCapaciteTd(annex1.getNombreEtudiants() / annex1.getNbrgrpTd());
        } else {
            annex1.setCapaciteTd(0);
        }

        if (annex1.getNbrgrpTp() != 0) {
            annex1.setCapaciteTp(annex1.getNombreEtudiants() / annex1.getNbrgrpTp());
        } else {
            annex1.setCapaciteTp(0);
        }

        // Sauvegarde dans la base
        return annex1Repository.save(annex1);
    }
}
