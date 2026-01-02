package src.Evenement;

import src.robot.Robot;
import src.incendie.Incendie;
import src.Simulation.Simulateur;
import src.carte.*;

/**
 * La classe {@code ExtinctionIncendie} représente un événement de lutte contre
 * un incendie par un robot. Cet événement gère la logique d'extinction en
 * fonction des capacités du robot et des caractéristiques de l'incendie.
 */
public class ExtinctionIncendie extends Evenement {

    /**
     * Le robot effectuant l'extinction.
     */
    private Robot robot;

    /**
     * L'incendie à éteindre.
     */
    private Incendie incendie;

    /**
     * La carte où l'incendie est localisé.
     */
    private Carte carte;

    /**
     * Le simulateur qui gère les événements.
     */
    private Simulateur simulateur;

    /**
     * Constructeur pour initialiser un événement d'extinction d'incendie.
     * 
     * @param date     La date de l'événement.
     * @param robot    Le robot affecté à l'extinction.
     * @param incendie L'incendie à éteindre.
     * @param carte    La carte associée à l'incendie.
     */
    public ExtinctionIncendie(double date, Robot robot, Incendie incendie, Carte carte) {
        super(date);
        this.robot = robot;
        this.incendie = incendie;
        this.carte = carte;
    }

    /**
     * Constructeur pour initialiser un événement d'extinction d'incendie avec un simulateur.
     * 
     * @param date       La date de l'événement.
     * @param robot      Le robot affecté à l'extinction.
     * @param incendie   L'incendie à éteindre.
     * @param carte      La carte associée à l'incendie.
     * @param simulateur Le simulateur qui gère les événements.
     */
    public ExtinctionIncendie(double date, Robot robot, Incendie incendie, Carte carte, Simulateur simulateur) {
        super(date);
        this.robot = robot;
        this.incendie = incendie;
        this.carte = carte;
        this.simulateur = simulateur;
    }

    /**
     * Exécute l'événement d'extinction d'incendie.
     * Le robot tente d'éteindre l'incendie en utilisant l'eau de son réservoir.
     * Si le réservoir est vide, le robot se remplit avant de continuer.
     * Si l'incendie est éteint, le robot est marqué comme disponible.
     */
    @Override
    public void execute() {
        // Vérifie si l'incendie est déjà éteint
        if (this.incendie.getNb_litres_pour_eteindre() <= 0) {
            this.robot.setEstDisponible(true);
        }

        if (this.incendie.getNb_litres_pour_eteindre() > 0) {
            while (robot.getReservoirEau() > 0 && this.incendie.getNb_litres_pour_eteindre() > 0) {
                this.robot.setReservoirEau(this.robot.getReservoirEau() - this.robot.getVolumeVerseParIntervention());
                this.incendie.setNb_litres_pour_eteindre(this.incendie.getNb_litres_pour_eteindre() - this.robot.getVolumeVerseParIntervention());
                this.robot.setTempsCourant(this.robot.getTempsCourant() + this.robot.getTempsIntervention());
            }

            if (this.robot.getReservoirEau() <= 0) {
                System.out.println("Réservoir vide! Le robot doit aller se remplir.");
                this.robot.remplirReservoir(this.carte, this.getDate(), this.simulateur);
                this.robot.setTempsCourant(this.robot.getTempsCourant() + this.robot.getTempsRemplissage());
                this.robot.setEstDisponible(true);
                this.incendie.setEstTraite(false);
            }

            if (this.incendie.getNb_litres_pour_eteindre() <= 0) {
                System.out.println("Incendie éteint à la position " + this.incendie.getPosition());
                this.robot.setEstDisponible(true);
            }
        }
    }

    /**
     * Retourne une copie de cet événement.
     * 
     * @return Une nouvelle instance de {@code ExtinctionIncendie} avec les mêmes attributs.
     */
    @Override
    public Evenement clone() {
        ExtinctionIncendie evenemExtinctionIncendie = new ExtinctionIncendie(this.getDate(), this.robot, this.incendie, this.carte);
        return evenemExtinctionIncendie;
    }
}
