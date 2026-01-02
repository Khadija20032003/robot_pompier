package src.donnees;

import java.util.List;
import src.carte.*;
import src.incendie.*;
import src.robot.*;

/**
 * La classe {@code DonneesSimulation} regroupe toutes les données nécessaires
 * pour simuler un environnement, incluant une carte, une liste d'incendies
 * et une liste de robots.
 */
public class DonneesSimulation {

    /**
     * La carte de la simulation.
     */
    private Carte carte;

    /**
     * La liste des incendies présents dans la simulation.
     */
    private List<Incendie> list_incendies;

    /**
     * La liste des robots présents dans la simulation.
     */
    private List<Robot> list_robots;

    /**
     * Constructeur pour initialiser les données de simulation avec une carte,
     * une liste d'incendies et une liste de robots.
     * 
     * @param carte         La carte de la simulation.
     * @param list_incendies La liste des incendies.
     * @param list_robots    La liste des robots.
     */
    public DonneesSimulation(Carte carte, List<Incendie> list_incendies, List<Robot> list_robots) {
        this.carte = carte;
        this.list_incendies = list_incendies;
        this.list_robots = list_robots;
    }

    /**
     * Retourne la carte de la simulation.
     * 
     * @return La carte associée à cette simulation.
     */
    public Carte getCarte() {
        return this.carte;
    }

    /**
     * Retourne la liste des incendies de la simulation.
     * 
     * @return Une liste contenant tous les incendies.
     */
    public List<Incendie> getIncendies() {
        return this.list_incendies;
    }

    /**
     * Retourne la liste des robots de la simulation.
     * 
     * @return Une liste contenant tous les robots.
     */
    public List<Robot> getRobots() {
        return this.list_robots;
    }

    /**
     * Ajoute un robot à la liste des robots de la simulation.
     * 
     * @param robot Le robot à ajouter.
     */
    public void ajouter_robot(Robot robot) {
        this.list_robots.add(robot);
    }

    /**
     * Ajoute un incendie à la liste des incendies de la simulation.
     * 
     * @param incendie L'incendie à ajouter.
     */
    public void ajouter_incendie(Incendie incendie) {
        this.list_incendies.add(incendie);
    }

    /**
     * Retourne une représentation textuelle des données de la simulation,
     * incluant la carte, les robots et les incendies.
     * 
     * @return Une chaîne de caractères décrivant les données de la simulation.
     */
    @Override
    public String toString() {
        String res = "Les données sont les suivantes:\n";
        res += "La carte:\n" + this.carte.toString() + "\n";
        res += "La liste des robots est:\n";
        for (Robot robot : this.list_robots) {
            res += robot.toString() + "\t";
        }
        res += "\n" + "La liste des incendies est:\n";
        for (Incendie incendie : this.list_incendies) {
            res += incendie.toString() + "\t";
        }
        return res;
    }
}
