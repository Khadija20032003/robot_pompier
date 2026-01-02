package src.Evenement;

import src.robot.*;
import src.carte.*;

/**
 * La classe abstraite {@code EvenementRobot} représente un événement lié à un robot.
 * Elle sert de base pour les événements spécifiques impliquant des interactions
 * entre un robot et la carte dans la simulation.
 */
public abstract class EvenementRobot extends Evenement {

    /**
     * Le robot impliqué dans cet événement.
     */
    private Robot robot;

    /**
     * La carte sur laquelle le robot interagit.
     */
    private Carte carte;

    /**
     * Constructeur pour initialiser un événement robot.
     * 
     * @param date  La date à laquelle l'événement doit se produire.
     * @param carte La carte sur laquelle le robot interagit.
     * @param robot Le robot impliqué dans cet événement.
     */
    public EvenementRobot(double date, Carte carte, Robot robot) {
        super(date);
        this.robot = robot;
        this.carte = carte;
    }

    /**
     * Retourne le robot impliqué dans cet événement.
     * 
     * @return Le robot concerné.
     */
    public Robot getRobot() {
        return this.robot;
    }

    /**
     * Retourne la carte sur laquelle le robot interagit.
     * 
     * @return La carte associée à cet événement.
     */
    public Carte getCarte() {
        return this.carte;
    }

    /**
     * Méthode abstraite à implémenter pour exécuter l'événement.
     * Chaque classe dérivée doit définir comment l'événement est exécuté.
     */
    @Override
    public abstract void execute();
}
