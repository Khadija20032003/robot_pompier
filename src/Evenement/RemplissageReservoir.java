package src.Evenement;

import src.carte.*;
import src.robot.*;
import src.Simulation.*;

/**
 * La classe {@code RemplissageReservoir} représente un événement où un robot remplit son réservoir d'eau.
 * Cet événement est programmé lorsqu'un robot a besoin de recharger son réservoir avant de continuer ses missions.
 */
public class RemplissageReservoir extends Evenement {

    /**
     * Le robot qui effectue le remplissage.
     */
    private Robot robot;

    /**
     * La carte sur laquelle le robot évolue.
     */
    private Carte carte;

    /**
     * Le simulateur qui gère les événements et les interactions.
     */
    private Simulateur simulateur;

    /**
     * Constructeur pour créer un événement de remplissage de réservoir.
     * 
     * @param date       La date à laquelle l'événement doit se produire.
     * @param carte      La carte où se déroule l'événement.
     * @param robot      Le robot qui effectue le remplissage.
     * @param simulateur Le simulateur gérant cet événement.
     */
    public RemplissageReservoir(double date, Carte carte, Robot robot, Simulateur simulateur) {
        super(date);
        this.robot = robot;
        this.carte = carte;
        this.simulateur = simulateur;
    }

    /**
     * Retourne le robot qui effectue le remplissage.
     * 
     * @return Le robot concerné par cet événement.
     */
    public Robot getRobot() {
        return this.robot;
    }

    /**
     * Exécute l'événement de remplissage du réservoir.
     * Cette méthode met à jour le niveau du réservoir d'eau du robot selon son type,
     * ajuste le temps courant du robot, et programme un événement de disponibilité
     * du robot une fois le remplissage terminé.
     */
    @Override
    public void execute() {
        // Remplir le réservoir en fonction du type de robot
        if (this.robot instanceof Drone) {
            this.robot.setReservoirEau(10000); // Capacité maximale pour un drone
        } else if (this.robot instanceof RobotRoue) {
            this.robot.setReservoirEau(5000); // Capacité maximale pour un robot à roues
        } else if (this.robot instanceof RobotChenilles) {
            this.robot.setReservoirEau(2000); // Capacité maximale pour un robot à chenilles
        }

        // Mettre à jour le temps courant du robot
        this.robot.setTempsCourant(this.robot.getTempsCourant() + this.robot.getTempsRemplissage());

        // Ajouter un événement indiquant que le robot est disponible après le remplissage
        RobotDisponible robotDisponible = new RobotDisponible(this.robot.getTempsCourant(), this.robot);
        simulateur.ajouterEvenement(robotDisponible);
    }

    /**
     * Crée une copie de cet événement de remplissage.
     * 
     * @return Une nouvelle instance de {@code RemplissageReservoir} avec les mêmes attributs.
     */
    @Override
    public RemplissageReservoir clone() {
        return new RemplissageReservoir(this.getDate(), this.carte, this.robot, this.simulateur);
    }
}
