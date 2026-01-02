package src.robot;

import src.carte.Carte;
import src.carte.Case;
import java.util.Map;

/**
 * Classe abstraite représentant un calculateur de chemin pour un robot.
 * Fournit la méthode abstraite {@code calculerChemin} pour implémenter 
 * des algorithmes de recherche de chemin.
 */
public abstract class Calculateur {
    
    /**
     * Méthode abstraite pour calculer le chemin optimal entre la position actuelle 
     * du robot et une destination donnée.
     *
     * @param carte La carte sur laquelle le robot se déplace.
     * @param robot Le robot qui se déplace.
     * @param destination La case de destination.
     * @return Un chemin sous forme de Map avec chaque case et le coût associé.
     */
    public abstract Map<Case, Double> calculerChemin(Carte carte, Robot robot, Case destination);
}