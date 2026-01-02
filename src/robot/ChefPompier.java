package src.robot;

import src.carte.*;
import src.incendie.Incendie;
import src.Evenement.*;
import src.donnees.*;
import src.Simulation.Simulateur;
import java.util.*;
import gui.*;

/**
 * La classe {@code ChefPompier} est responsable de la coordination des robots pour
 * éteindre les incendies sur une carte. Elle assigne les robots aux incendies
 * en fonction de leur disponibilité et de la proximité des incendies.
 */
public class ChefPompier {

    /**
     * La carte où les robots et incendies sont situés.
     */
    private Carte carte;

    /**
     * La liste des incendies présents sur la carte.
     */
    private List<Incendie> incendies;

    /**
     * La liste des robots disponibles pour intervenir.
     */
    private List<Robot> robots;

    /**
     * Le simulateur pour gérer les événements liés aux robots et incendies.
     */
    private Simulateur simulateur;

    /**
     * Constructeur pour initialiser le ChefPompier avec les données nécessaires.
     * 
     * @param carte      La carte de la simulation.
     * @param incendies  La liste des incendies présents sur la carte.
     * @param robots     La liste des robots disponibles pour intervenir.
     * @param simulateur Le simulateur gérant les événements.
     */
    public ChefPompier(Carte carte, List<Incendie> incendies, List<Robot> robots, Simulateur simulateur) {
        this.carte = carte;
        this.incendies = incendies;
        this.robots = robots;
        this.simulateur = simulateur;
    }

    /**
     * Coordonne les robots pour éteindre les incendies. Les incendies sont assignés
     * aux robots disponibles en fonction de leur proximité et de leur accessibilité.
     * Les robots effectuent les déplacements nécessaires et procèdent à l'extinction.
     * 
     * @param date La date à laquelle les ordres doivent être exécutés.
     */
    public void envoyerOrdre(long date) {
        // Met à jour l'état des incendies pour les traiter
        for (Incendie incendie : incendies) {
            if (incendie.getNb_litres_pour_eteindre() > 0 && !incendie.getEstTraite()) {
                incendie.setEstTraite(false);
            }
        }

        // Continue tant qu'il y a des incendies non éteints
        while (incendies.stream().anyMatch(incendie -> incendie.getNb_litres_pour_eteindre() > 0)) {
            for (Robot robot : robots) {
                if (!robot.estDisponible()) continue;

                PriorityQueue<RobotTemps> tempsVersIncendies = new PriorityQueue<>();
                for (Incendie incendie : incendies) {
                    DeplacementRobot deplacementpossible = new DeplacementRobot(robot.getTempsCourant(), carte, robot, incendie.getPosition(), simulateur);

                    if (incendie.getNb_litres_pour_eteindre() > 0 && !incendie.getEstTraite() && deplacementpossible.estAccessible()) {
                        double temps = robot.calculerTemps(carte, incendie.getPosition());
                        tempsVersIncendies.add(new RobotTemps(incendie, temps));
                    }
                }

                if (!tempsVersIncendies.isEmpty()) {
                    RobotTemps incendieLePlusProche = tempsVersIncendies.poll();
                    Incendie incendieCible = incendieLePlusProche.getIncendie();
                    incendieCible.setEstTraite(true);

                    List<DeplacementRobot> listeDeplacement = robot.seDeplacerVersIncendie(carte, incendieCible.getPosition(), robot.getTempsCourant());
                    robot.setPosition(incendieCible.getPosition());
                    robot.setEstDisponible(false);

                    if (listeDeplacement != null) {
                        for (DeplacementRobot deplacementRobot : listeDeplacement) {
                            simulateur.ajouterEvenement(deplacementRobot);
                        }
                    }

                    if (robot.getReservoirEau() >= 0) {
                        ExtinctionIncendie extinctionIncendie = new ExtinctionIncendie(robot.getTempsCourant(), robot, incendieCible, carte, this.simulateur);
                        simulateur.ajouterEvenement(extinctionIncendie);
                    }
                }
            }
        }
    }

    /**
     * Classe interne {@code RobotTemps} utilisée pour associer un robot à un incendie
     * en fonction du temps nécessaire pour atteindre l'incendie.
     */
    private static class RobotTemps implements Comparable<RobotTemps> {
        private Incendie incendie;
        private double temps;

        /**
         * Constructeur pour initialiser la relation entre un robot et un incendie.
         * 
         * @param incendie L'incendie ciblé.
         * @param temps    Le temps estimé pour atteindre l'incendie.
         */
        public RobotTemps(Incendie incendie, double temps) {
            this.incendie = incendie;
            this.temps = temps;
        }

        /**
         * Retourne l'incendie associé.
         * 
         * @return L'incendie ciblé.
         */
        public Incendie getIncendie() {
            return incendie;
        }

        /**
         * Retourne le temps estimé pour atteindre l'incendie.
         * 
         * @return Le temps estimé.
         */
        public double getTemps() {
            return temps;
        }

        /**
         * Compare deux objets {@code RobotTemps} en fonction de leur temps estimé.
         * 
         * @param other L'autre instance de {@code RobotTemps} à comparer.
         * @return Un entier négatif, zéro ou positif selon l'ordre des temps.
         */
        @Override
        public int compareTo(RobotTemps other) {
            return Double.compare(this.temps, other.temps);
        }
    }
}
