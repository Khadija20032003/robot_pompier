package src.test;


import src.Simulation.*;
import src.Evenement.*;
import src.carte.*;
import src.donnees.*;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Scanner;
import java.util.zip.DataFormatException;
import src.robot.*;

/**
 * Classe de test pour le déplacement du robot dans une carte simulée.
 * Cette classe permet de charger des données de simulation à partir d'un fichier de carte,
 * de choisir un algorithme (Dijkstra ou A*) pour calculer le chemin optimal, 
 * puis de déplacer le robot le long de ce chemin.
 */

public class TestDeplacementRobot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demander à l'utilisateur de choisir un algorithme pour le calcul du chemin
        System.out.println("Choisissez l'algorithme : 1 pour Dijkstra, 2 pour A*");
        int choix = scanner.nextInt();

        Calculateur calculateur;
        if (choix == 1) {
            calculateur = new CalculateurDijkstra();
            System.out.println("Algorithme choisi : Dijkstra");
        } else {
            calculateur = new CalculateurAStar();
            System.out.println("Algorithme choisi : A*");
        }
        try {
            // Charger les données de simulation
            DonneesSimulation donnees = LecteurDonnees.creeDonnees("Cartes/spiralOfMadness-50x50.map");
        
            // Initialiser le simulateur avec les données
            Simulateur simulateur = new Simulateur(donnees);
            Carte carte = donnees.getCarte();
            Robot robot = donnees.getRobots().get(0); // // Récupérer le premier robot de la liste
            if(robot == null) {
                System.err.println("Le robot choisi n'existe pas");
                return;
            }



            // Définir la destination pour le robot
            Case caseDestination = carte.getCase(8, 4); 

            // Mesurer le temps d'exécution de l'algorithme de calcul de chemin
            long startTime = System.nanoTime();
            Map<Case, Double> cheminOptimal = calculateur.calculerChemin(carte, robot, caseDestination);
            long endTime = System.nanoTime();

            // Vérifier si un chemin vers la destination a été trouvé
            if(cheminOptimal == null || !cheminOptimal.containsKey(caseDestination)){
                System.err.println("Le robot ne peut pas accéder à la case choisi" + caseDestination);
            }
            // Afficher la durée d'exécution de l'algorithme
            long duration = (endTime - startTime) / 1_000_000;
            System.out.println("Durée d'exécution de l'algorithme : " + duration + " millisecondes");

           
            // Initialiser les variables pour le déplacement du robot
            DeplacementRobot deplacement;
            double temps=0;

            // Parcourir chaque case du chemin optimal et simuler le déplacement
            for (Map.Entry<Case, Double> entry : cheminOptimal.entrySet()) {
                Case prochaineCase =entry.getKey();
                double date = entry.getValue();
                System.out.println("je suis la date : " + date);
                deplacement = new DeplacementRobot(temps, carte, robot, prochaineCase);
                temps += 1;
                simulateur.ajouterEvenement(deplacement);
                // Afficher la position et le coût de déplacement
                System.out.println("Robot déplacé à la position : " + prochaineCase + " avec un coût de " + date);
            }
            
        } catch (FileNotFoundException | DataFormatException e) {
            e.printStackTrace();
        }
        finally {
            scanner.close();
        }
    }
}
