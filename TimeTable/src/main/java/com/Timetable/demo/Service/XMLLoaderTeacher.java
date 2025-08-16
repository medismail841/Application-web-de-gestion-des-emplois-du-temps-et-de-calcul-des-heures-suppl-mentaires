package com.Timetable.demo.Service;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
@Service  // Ajoute cette annotation pour que Spring gère ce bean

public class XMLLoaderTeacher {

	// Méthode pour charger le fichier XML
    public Document loadXML(String filePath) throws Exception {
        // Créer un objet File pour le fichier XML
        File xmlFile = new File(filePath); // Le chemin de ton fichier XML
        // Créer une instance de DocumentBuilderFactory
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        // Créer un DocumentBuilder pour analyser le fichier XML
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Analyser le fichier XML et retourner le Document
        return builder.parse(xmlFile);
    }
}
