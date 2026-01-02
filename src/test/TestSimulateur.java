package src.test;


import src.Simulation.*;
import src.donnees.LecteurDonnees;
import src.robot.Robot;
import src.donnees.DonneesSimulation;
import java.util.zip.DataFormatException;
import src.Evenement.DeplacementRobot;
import src.carte.*;


import java.io.FileNotFoundException;

public class TestSimulateur {
    public static void main(String[] args) {
        try {
            // Lecture des données à partir du fichier
            DonneesSimulation donnees = LecteurDonnees.creeDonnees("Cartes/spiralOfMadness-50x50.map");

            // Création du simulateur avec les données lues
            Simulateur simulateur = new Simulateur(donnees);
            Carte carte = donnees.getCarte();
            Robot robot1 = donnees.getRobots().get(0);

            DeplacementRobot deplacementRobot1 = new DeplacementRobot(1, carte, robot1, carte.getVoisin(robot1.getPosition(),Direction.OUEST));
            simulateur.ajouterEvenement(deplacementRobot1);
            DeplacementRobot deplacementRobot2 = new DeplacementRobot(2, carte, robot1, carte.getVoisin(robot1.getPosition(),Direction.EST));
            simulateur.ajouterEvenement(deplacementRobot2);
            DeplacementRobot deplacementRobot3 = new DeplacementRobot(3, carte, robot1, carte.getVoisin(robot1.getPosition(),Direction.OUEST));
            simulateur.ajouterEvenement(deplacementRobot3);
        } catch (FileNotFoundException | DataFormatException e) {
            e.printStackTrace();
        }
    }
}
