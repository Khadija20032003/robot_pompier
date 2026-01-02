package src.robot;

import src.carte.*;
import java.util.*;

/**
 * Classe {@code CalculateurAStar} implémentant l'algorithme A* pour trouver le chemin
 * optimal entre la position actuelle d'un robot et une destination sur une carte.
 * L'algorithme utilise une heuristique pour estimer le coût restant vers la destination.
 */
public class CalculateurAStar extends Calculateur {

    /**
     * Calcule le chemin optimal en utilisant l'algorithme A*.
     * 
     * @param carte       La carte sur laquelle le robot se déplace.
     * @param robot       Le robot qui effectue le déplacement.
     * @param destination La case de destination.
     * @return Une map contenant chaque case du chemin et son coût associé.
     *         Retourne {@code null} si aucun chemin n'est trouvé.
     */
    @Override
    public Map<Case, Double> calculerChemin(Carte carte, Robot robot, Case destination) {
        Map<Case, Double> gScore = new HashMap<>();
        Map<Case, Double> fScore = new HashMap<>();
        Map<Case, Case> predecesseurs = new HashMap<>();

        Comparator<Case> comparator = Comparator.comparingDouble(fScore::get);
        PriorityQueue<Case> openSet = new PriorityQueue<>(comparator);

        Case start = robot.getPosition();
        gScore.put(start, 0.0);
        fScore.put(start, heuristic(start, destination, robot));

        openSet.add(start);

        while (!openSet.isEmpty()) {
            Case courant = openSet.poll();
            if (courant.equals(destination)) {
                return reconstruireChemin(predecesseurs, gScore, destination);
            }

            for (Map.Entry<Case, Double> voisinEntry : robot.calculerTempsVoisin(carte, courant).entrySet()) {
                Case voisin = voisinEntry.getKey();
                double tentativeGScore = gScore.getOrDefault(courant, Double.MAX_VALUE) + voisinEntry.getValue();

                if (tentativeGScore < gScore.getOrDefault(voisin, Double.MAX_VALUE)) {
                    predecesseurs.put(voisin, courant);
                    gScore.put(voisin, tentativeGScore);
                    fScore.put(voisin, tentativeGScore + heuristic(voisin, destination, robot));

                    if (!openSet.contains(voisin)) {
                        openSet.add(voisin);
                    }
                }
            }
        }
        return null; // Pas de chemin trouvé
    }

    /**
     * Calcule une heuristique pour estimer le coût restant jusqu'à la destination.
     * L'heuristique est basée sur la distance euclidienne divisée par la vitesse
     * maximale du robot sur les terrains possibles.
     * 
     * @param a      La case de départ.
     * @param b      La case de destination.
     * @param robot  Le robot qui se déplace.
     * @return Le coût estimé pour atteindre la destination.
     */
    private double heuristic(Case a, Case b, Robot robot) {
        double distance = Math.sqrt(Math.pow(a.getLigne() - b.getLigne(), 2) + Math.pow(a.getColonne() - b.getColonne(), 2));
        double vitesseMax = Double.MIN_VALUE;

        for (NatureTerrain terrain : NatureTerrain.values()) {
            double vitesseTerrain = robot.getVitesseTerrain(terrain);
            if (vitesseTerrain > vitesseMax) {
                vitesseMax = vitesseTerrain;
            }
        }
        return distance / vitesseMax;
    }

    /**
     * Reconstruit le chemin optimal à partir de la map des prédécesseurs.
     * 
     * @param predecesseurs La map des cases prédécesseurs permettant de remonter le chemin.
     * @param gScore        La map des coûts pour chaque case.
     * @param destination   La case de destination.
     * @return Une map contenant le chemin optimal avec chaque case et son coût associé.
     */
    private Map<Case, Double> reconstruireChemin(Map<Case, Case> predecesseurs, Map<Case, Double> gScore, Case destination) {
        Map<Case, Double> chemin = new LinkedHashMap<>();
        Case courant = destination;

        while (courant != null && gScore.containsKey(courant)) {
            chemin.put(courant, gScore.get(courant));
            courant = predecesseurs.get(courant);
        }

        List<Map.Entry<Case, Double>> entries = new ArrayList<>(chemin.entrySet());
        Collections.reverse(entries);
        Map<Case, Double> cheminInverse = new LinkedHashMap<>();
        for (Map.Entry<Case, Double> entry : entries) {
            cheminInverse.put(entry.getKey(), entry.getValue());
        }

        return cheminInverse;
    }
}
