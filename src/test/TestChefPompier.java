package src.test;

import src.Simulation.*;
import src.robot.*;
import src.carte.*;
import src.donnees.*;
import java.io.FileNotFoundException;
import java.util.zip.DataFormatException;
import src.incendie.Incendie;
import src.Evenement.*;
import java.util.*;

public class TestChefPompier {
    public static void main(String[] args) {
        try {
            // Vérifier si un nom de fichier a été fourni
            if (args.length == 0) {
                System.out.println("Usage: java TestChefPompier <NomCarte>");
                System.out.println("Exemple: java TestChefPompier Cartes/spiralOfMadness-50x50.map");
                return;
            }
            
            // Utiliser le nom du fichier passé comme argument
            String fileName = args[0];
            System.out.println("Chargement de la carte depuis le fichier : " + fileName);
            
            // Charger les données de simulation
            DonneesSimulation donnees = LecteurDonnees.creeDonnees(fileName);
            
            // Initialiser les données nécessaires
            Carte carte = donnees.getCarte();
            List<Incendie> incendies = donnees.getIncendies();
            List<Robot> robots = donnees.getRobots();
            
            Simulateur simulateur = new Simulateur(donnees);
            
            // Créer un objet ChefPompier
            ChefPompier chefPompier = new ChefPompier(carte, incendies, robots, simulateur);
            
            // Appeler la méthode envoyerOrdre pour commencer à affecter des robots aux incendies
            chefPompier.envoyerOrdre(1);

        } catch (FileNotFoundException | DataFormatException e) {
            e.printStackTrace();
        }
    }
}
