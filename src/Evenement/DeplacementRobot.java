package src.Evenement;

import src.carte.*;
import java.util.*;
import src.robot.*;
import src.Simulation.*;

/**
 * La classe {@code DeplacementRobot} représente un événement de déplacement d'un robot
 * vers une destination donnée sur une carte.
 * Elle gère le calcul du chemin et l'exécution du déplacement.
 */
public class DeplacementRobot extends EvenementRobot {

    /**
     * Direction dans laquelle le robot se déplace (optionnel, non utilisée dans cette implémentation).
     */
    private Direction direction;

    /**
     * Case destination où le robot doit se rendre.
     */
    private Case destination;

    /**
     * Simulateur pour gérer les événements associés au déplacement.
     */
    private Simulateur simulateur;

    /**
     * Instance du calculateur de chemin utilisant l'algorithme de Dijkstra.
     */
    private CalculateurDijkstra calculateur = new CalculateurDijkstra();

    /**
     * Constructeur pour initialiser un déplacement de robot vers une destination donnée.
     * 
     * @param date        La date de l'événement.
     * @param carte       La carte sur laquelle le déplacement a lieu.
     * @param robot       Le robot concerné par le déplacement.
     * @param destination La case destination du déplacement.
     */
    public DeplacementRobot(double date, Carte carte, Robot robot, Case destination) {
        super(date, carte, robot);
        this.destination = destination;
    }

    /**
     * Constructeur pour initialiser un déplacement de robot avec un simulateur.
     * 
     * @param date        La date de l'événement.
     * @param carte       La carte sur laquelle le déplacement a lieu.
     * @param robot       Le robot concerné par le déplacement.
     * @param destination La case destination du déplacement.
     * @param simulateur  Le simulateur qui gère les événements.
     */
    public DeplacementRobot(double date, Carte carte, Robot robot, Case destination, Simulateur simulateur) {
        super(date, carte, robot);
        this.destination = destination;
        this.simulateur = simulateur;
    }

    /**
     * Vérifie si la destination est accessible pour le robot.
     * 
     * @return {@code true} si la destination est accessible, {@code false} sinon.
     */
    public boolean estAccessible() {
        // Obtenir le chemin optimal de la position actuelle à la destination
        Map<Case, Double> chemin = calculateur.calculerChemin(this.getCarte(), this.getRobot(), this.destination);
        if (chemin == null) {
            return false;
        }
        return chemin.containsKey(this.destination);
    }

    /**
     * Exécute le déplacement du robot vers la destination.
     * Met à jour la position du robot.
     */
    @Override
    public void execute() {
        Case nouvellePosition = this.destination;
        this.getRobot().setPosition(nouvellePosition);
        System.out.println("Robot déplacé à la position : " + nouvellePosition);
        System.out.println("Position du robot : " + this.getRobot().getPosition().getLigne() + " " + this.getRobot().getPosition().getColonne());
    }

    /**
     * Clone l'événement de déplacement, en copiant ses attributs.
     * 
     * @return Une copie de l'instance actuelle de {@code DeplacementRobot}.
     */
    @Override
    public DeplacementRobot clone() {
        DeplacementRobot deplacementRobot = new DeplacementRobot(this.getDate(), this.getCarte(), this.getRobot(), this.destination);
        deplacementRobot.calculateur = this.calculateur;
        deplacementRobot.direction = this.direction;
        deplacementRobot.destination = this.destination;
        return deplacementRobot;
    }
}
