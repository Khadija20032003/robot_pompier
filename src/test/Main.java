package src.test;


import src.donnees.*;
import src.carte.*;
import src.incendie.*;
import src.robot.*;
import java.io.FileNotFoundException;
import java.util.zip.DataFormatException;

public class Main {

    public static void main(String[] args) {
        try {
            // Test de la lecture des données
            System.out.println("Début de la lecture des données...");
            
            DonneesSimulation donnees = LecteurDonnees.creeDonnees("Cartes/mushroomOfHell-20x20.map");
            System.out.println("Données lues avec succès.");

            // Affiche les détails de la carte
            System.out.println("=== Détails de la carte ===");
            Carte carte = donnees.getCarte();
            System.out.println("Nombre de lignes : " + carte.getNbLignes());
            System.out.println("Nombre de colonnes : " + carte.getNbColonnes());
            System.out.println("Taille des cases : " + carte.getTailleCases());

            // Affiche les détails des incendies
            System.out.println("\n=== Détails des incendies ===");
            for (Incendie incendie : donnees.getIncendies()) {
                System.out.println("Position : (" + incendie.getPosition().getLigne() + ", " 
                    + incendie.getPosition().getColonne() + "), Nombre de litres pour eteindre : " + incendie.getNb_litres_pour_eteindre());
            }

            // Affiche les détails des robots
            System.out.println("\n=== Détails des robots ===");
            for (Robot robot : donnees.getRobots()) {
                System.out.println("Position : (" + robot.getPosition().getLigne() + ", "
                    + robot.getPosition().getColonne() + "), Type : " + robot.getClass().getSimpleName()
                    + ", Vitesse : " + robot.getVitesse());
            }

        } catch (FileNotFoundException e) {
            System.err.println("Fichier non trouvé: " + e.getMessage());
        } catch (DataFormatException e) {
            System.err.println("Format de données incorrect: " + e.getMessage());
        } catch (Exception e) {
            // Attraper toute autre exception inattendue pour déboguer
            e.printStackTrace();
        }
    }
}
