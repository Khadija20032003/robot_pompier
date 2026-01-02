package src.donnees;

import java.io.*;
import java.util.*;
import java.util.zip.DataFormatException;

import src.carte.*;
import src.robot.*;
import src.incendie.*;

/**
 * La classe {@code LecteurDonnees} est responsable de lire et de créer les données nécessaires
 * pour une simulation à partir d'un fichier d'entrée.
 */
public class LecteurDonnees {

    /**
     * Scanner pour lire les données du fichier.
     */
    private Scanner scanner;

    /**
     * Constructeur privé pour initialiser le lecteur avec un fichier.
     *
     * @param fichierDonnees Le chemin du fichier contenant les données.
     * @throws FileNotFoundException Si le fichier n'est pas trouvé.
     */
    private LecteurDonnees(String fichierDonnees) throws FileNotFoundException {
        scanner = new Scanner(new File(fichierDonnees));
        scanner.useLocale(Locale.US);
    }

    /**
     * Méthode statique pour lire et créer les données de simulation à partir d'un fichier.
     *
     * @param fichierDonnees Le chemin du fichier contenant les données de simulation.
     * @return Une instance de {@code DonneesSimulation} avec les données lues.
     * @throws FileNotFoundException Si le fichier n'est pas trouvé.
     * @throws DataFormatException   Si le format des données est incorrect.
     */
    public static DonneesSimulation creeDonnees(String fichierDonnees) throws FileNotFoundException, DataFormatException {
        LecteurDonnees lecteur = new LecteurDonnees(fichierDonnees);
        Carte carte = lecteur.creeCarte();
        List<Incendie> incendies = lecteur.creeIncendies();
        List<Robot> robots = lecteur.creeRobots();
        lecteur.scanner.close();
        return new DonneesSimulation(carte, incendies, robots);
    }

    /**
     * Lit et crée une carte à partir des données du fichier.
     *
     * @return Une instance de {@code Carte} représentant la carte lue.
     * @throws DataFormatException Si le format des données de la carte est incorrect.
     */
    private Carte creeCarte() throws DataFormatException {
        ignorerCommentaires();
        try {
            int nbLignes = scanner.nextInt();
            int nbColonnes = scanner.nextInt();
            int tailleCases = scanner.nextInt();
            Carte carte = new Carte(nbLignes, nbColonnes, tailleCases);

            for (int lig = 0; lig < nbLignes; lig++) {
                for (int col = 0; col < nbColonnes; col++) {
                    NatureTerrain nature = creeCase();
                    carte.addCase(new Case(lig, col, nature));
                }
            }
            return carte;
        } catch (NoSuchElementException e) {
            throw new DataFormatException("Format invalide. Attendu: nbLignes nbColonnes tailleCases");
        }
    }

    /**
     * Lit et crée une case à partir des données du fichier.
     *
     * @return La {@code NatureTerrain} de la case lue.
     * @throws DataFormatException Si le format des données de la case est incorrect.
     */
    private NatureTerrain creeCase() throws DataFormatException {
        ignorerCommentaires();
        String chaineNature = scanner.next();
        try {
            NatureTerrain nature = NatureTerrain.valueOf(chaineNature);
            verifierLigneTerminee();
            return nature;
        } catch (IllegalArgumentException e) {
            throw new DataFormatException("Format invalide : nature inconnue " + chaineNature);
        }
    }

    /**
     * Lit et crée la liste des incendies à partir des données du fichier.
     *
     * @return Une liste d'objets {@code Incendie}.
     * @throws DataFormatException Si le format des données des incendies est incorrect.
     */
    private List<Incendie> creeIncendies() throws DataFormatException {
        ignorerCommentaires();
        List<Incendie> listIncendies = new ArrayList<>();
        int nbIncendies = scanner.nextInt();

        for (int i = 0; i < nbIncendies; i++) {
            int lig = scanner.nextInt();
            int col = scanner.nextInt();
            int intensite = scanner.nextInt();
            listIncendies.add(new Incendie(new Case(lig, col, NatureTerrain.TERRAIN_LIBRE), intensite));
        }
        return listIncendies;
    }

    /**
     * Lit et crée la liste des robots à partir des données du fichier.
     *
     * @return Une liste d'objets {@code Robot}.
     * @throws DataFormatException Si le format des données des robots est incorrect.
     */
    private List<Robot> creeRobots() throws DataFormatException {
        ignorerCommentaires();
        List<Robot> listRobots = new ArrayList<>();
        int nbRobots = scanner.nextInt();

        for (int i = 0; i < nbRobots; i++) {
            int lig = scanner.nextInt();
            int col = scanner.nextInt();
            String typeRobot = scanner.next();
            double vitesse = getVitesseFromScannerOrDefault(typeRobot);
            listRobots.add(creerRobot(typeRobot, new Case(lig, col, NatureTerrain.TERRAIN_LIBRE), vitesse));
        }
        return listRobots;
    }

    /**
     * Crée un robot en fonction de son type et de sa vitesse.
     *
     * @param typeRobot     Le type du robot (ex: DRONE, ROUES, CHENILLES, PATTES).
     * @param positionRobot La position initiale du robot.
     * @param vitesse       La vitesse du robot.
     * @return Une instance de {@code Robot}.
     */
    private Robot creerRobot(String typeRobot, Case positionRobot, double vitesse) {
        return switch (typeRobot.toUpperCase()) {
            case "DRONE" -> new Drone(positionRobot, vitesse);
            case "ROUES" -> new RobotRoue(positionRobot, vitesse);
            case "CHENILLES" -> new RobotChenilles(positionRobot, vitesse);
            case "PATTES" -> new RobotPattes(positionRobot, vitesse);
            default -> throw new IllegalArgumentException("Type de robot inconnu : " + typeRobot);
        };
    }

    /**
     * Lit la vitesse spécifiée dans le fichier ou utilise une vitesse par défaut.
     *
     * @param typeRobot Le type du robot.
     * @return La vitesse spécifiée ou la vitesse par défaut.
     */
    private double getVitesseFromScannerOrDefault(String typeRobot) {
        String line = scanner.nextLine().trim();
        String[] tokens = line.split("\\s+");

        if (tokens.length > 0) {
            try {
                return Double.parseDouble(tokens[0]);
            } catch (NumberFormatException e) {
                return getVitesseParDefaut(typeRobot);
            }
        } else {
            return getVitesseParDefaut(typeRobot);
        }
    }

    /**
     * Retourne la vitesse par défaut pour un type de robot.
     *
     * @param typeRobot Le type du robot.
     * @return La vitesse par défaut.
     */
    private double getVitesseParDefaut(String typeRobot) {
        return switch (typeRobot.toUpperCase()) {
            case "DRONE" -> 100.0;
            case "ROUES" -> 80.0;
            case "CHENILLES" -> 60.0;
            case "PATTES" -> 30.0;
            default -> throw new IllegalArgumentException("Type de robot inconnu : " + typeRobot);
        };
    }

    /**
     * Ignore les lignes de commentaires dans le fichier.
     */
    private void ignorerCommentaires() {
        while (scanner.hasNext("#.*")) {
            scanner.nextLine();
        }
    }

    /**
     * Vérifie qu'une ligne ne contient pas de données supplémentaires.
     *
     * @throws DataFormatException Si des données en trop sont trouvées.
     */
    private void verifierLigneTerminee() throws DataFormatException {
        if (scanner.findInLine("(\\d+)") != null) {
            throw new DataFormatException("Format invalide, données en trop.");
        }
    }
}
