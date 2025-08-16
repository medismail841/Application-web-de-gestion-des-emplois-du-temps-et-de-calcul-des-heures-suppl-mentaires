package com.Timetable.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Timetable.demo.Model.Subject;
import com.Timetable.demo.Repository.SubjectRepository;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Subject> findSubjectsByDiplomaId(Long diplomaId) {
        return subjectRepository.findSubjectsByDiplomaId(diplomaId);
    }
    
    // Nouvelle méthode pour Classyear
    public List<Subject> findSubjectsByClassyearId(Long classyearId) {
        return subjectRepository.findSubjectsByClassyearId(classyearId);
    }
}

