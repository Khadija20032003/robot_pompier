package src.Simulation;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import src.carte.*;
import src.incendie.*;
import src.robot.*;
import src.donnees.*;
import src.Evenement.*;
import gui.*;

public class Simulateur implements Simulable {
    private GUISimulator gui;
    private Carte carte;
    private List<Incendie> incendies;
    private List<Robot> robots;
    private PriorityQueue<Evenement> fileEvenements;
    private final int tailleCase;

    // Sauvegardes pour redémarrage
    private final Carte carteInitiale;
    private final List<Incendie> incendiesInitiaux;
    private final List<Robot> robotsInitiaux;
    private final PriorityQueue<Evenement> evenementsInitiaux;

    // Chemins des images
    private final String cheminImageEau = "image/eau.png";
    private final String cheminImageForet = "image/foret.png";
    private final String cheminImageRoche = "image/roche.png";
    private final String cheminImageHabitat = "image/habitat.png";
    private final String cheminImageTerrainLibre = "image/terrainlibre.png";
    private final String cheminImageDrone = "image/drone.png";
    private final String cheminImageRobotChenilles = "image/robotchenilles.png";
    private final String cheminImageRobotRoues = "image/robotroues.png";
    private final String cheminImageRobotPattes = "image/robotpattes.png";
    private final String cheminImageIncendie = "image/incendie.png";

    // Constructeur
    public Simulateur(DonneesSimulation donnees) {
        this.carte = donnees.getCarte();
        this.incendies = donnees.getIncendies();
        this.robots = donnees.getRobots();
        this.fileEvenements = new PriorityQueue<>();
        
        // Initialisation et sauvegardes
        this.carteInitiale = this.carte.copie();
        this.incendiesInitiaux = new ArrayList<>(incendies);
        this.robotsInitiaux = clonerRobots(robots);
        this.evenementsInitiaux = new PriorityQueue<>();
        
        this.tailleCase = calculerTailleCase(8000, 1000);
        
        // Initialisation GUI
        this.gui = new GUISimulator(8000, 1000, Color.WHITE);
        this.gui.setSimulable(this);
        
        afficherCarteEtIncendies();
    }

    // Clonage des robots
    private List<Robot> clonerRobots(List<Robot> robots) {
        List<Robot> clones = new ArrayList<>();
        for (Robot robot : robots) {
            Robot clone = robot.clone();
            clones.add(clone);
        }
        return clones;
    }

    // Calcul de la taille de chaque case pour le redimensionnement
    private int calculerTailleCase(int largeurFenetre, int hauteurFenetre) {
        return Math.min(largeurFenetre / carte.getNbColonnes(), hauteurFenetre / carte.getNbLignes());
    }

    // Affichage de la carte, incendies et robots
    private void afficherCarteEtIncendies() {
        for (int i = 0; i < carte.getNbLignes(); i++) {
            for (int j = 0; j < carte.getNbColonnes(); j++) {
                Case c = carte.getCase(i, j);
                ajouterElementGraphique(c, i, j);
            }
        }
    }

    private void ajouterElementGraphique(Case c, int i, int j) {
        String cheminImageTerrain = switch (c.getNatureTerrain()) {
            case EAU -> cheminImageEau;
            case FORET -> cheminImageForet;
            case ROCHE -> cheminImageRoche;
            case TERRAIN_LIBRE -> cheminImageTerrainLibre;
            case HABITAT -> cheminImageHabitat;
            default -> null;
        };
        
        if (cheminImageTerrain != null) {
            gui.addGraphicalElement(new ImageElement(j * tailleCase, i * tailleCase, cheminImageTerrain, tailleCase, tailleCase, null));
        }

        incendies.stream()
                .filter(incendie -> incendie.getPosition().equals(c) && incendie.getNb_litres_pour_eteindre() > 0)
                .findFirst()
                .ifPresent(incendie -> gui.addGraphicalElement(new ImageElement(j * tailleCase, i * tailleCase, cheminImageIncendie, tailleCase, tailleCase, null)));

        robots.stream()
                .filter(robot -> robot.getPosition().equals(c))
                .forEach(robot -> gui.addGraphicalElement(new ImageElement(j * tailleCase, i * tailleCase, getCheminImageRobot(robot), tailleCase, tailleCase, null)));
    }

    private String getCheminImageRobot(Robot robot) {
        return switch (robot.getClass().getSimpleName()) {
            case "RobotRoue" -> cheminImageRobotRoues;
            case "RobotChenilles" -> cheminImageRobotChenilles;
            case "RobotPattes" -> cheminImageRobotPattes;
            case "Drone" -> cheminImageDrone;
            default -> null;
        };
    }

    // Exécution du prochain événement
    @Override
    public void next() {
        if (!fileEvenements.isEmpty()) {
            fileEvenements.poll().execute();
            gui.reset();
            afficherCarteEtIncendies();
        } else {
            System.out.println("Aucun événement à exécuter.");
        }
    }

    // Redémarrage de la simulation
    @Override
    public void restart() {
        System.out.println("Redémarrage de la simulation.");
        this.carte = this.carteInitiale.copie();
        for (int i = 0; i < incendies.size(); i++) {
            incendies.get(i).setNb_litres_pour_eteindre(incendiesInitiaux.get(i).getNb_litres_pour_eteindre());
        }

        for (int i = 0; i < robots.size(); i++) {
            Robot robot = robots.get(i);
            Robot robotInitial = robotsInitiaux.get(i);
            robot.setPosition(robotInitial.getPosition());
            robot.setVitesse(robotInitial.getVitesse());
            robot.setReservoirEau(robotInitial.getReservoirEau());
            System.out.println("Position de robot après restart: Ligne " + robot.getPosition().getLigne() + ", Colonne " + robot.getPosition().getColonne());
        }

        fileEvenements.clear();
        evenementsInitiaux.forEach(e -> fileEvenements.add(e.clone()));
        gui.reset();
        afficherCarteEtIncendies();
    }

    // Ajouter un événement
    public void ajouterEvenement(Evenement evenement) {
        fileEvenements.add(evenement);
        evenementsInitiaux.add(evenement.clone());
        System.out.println("Événements en file : " + fileEvenements.size());
    }
}
