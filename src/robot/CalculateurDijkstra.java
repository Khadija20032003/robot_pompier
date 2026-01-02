package src.robot;

import src.carte.*;
import java.util.*;

/**
 * Implémentation de l'algorithme de Dijkstra pour calculer le chemin le plus court pour un robot.
 * Cet algorithme explore les voisins de chaque case en utilisant une file de priorité pour assurer
 * que le chemin le moins coûteux est exploré en premier.
 */

public class CalculateurDijkstra extends Calculateur{

     // // Méthode pour reconstruire le chemin en partant de la destination
     private Map<Case, Double> reconstruireChemin(Map<Case, Case> predecesseurs, Map<Case, Double> durees, Case destination) {
            Map<Case, Double> cheminOptimal = new LinkedHashMap<>();
            Case courant = destination;
         
            while (courant != null && durees.containsKey(courant)) {
                 cheminOptimal.put(courant, durees.get(courant));
                courant = predecesseurs.get(courant);
                }
 
         // Inverser l'ordre pour partir de la case de départ
            Map<Case, Double> cheminOptimalInverse = new LinkedHashMap<>();
            List<Map.Entry<Case, Double>> entries = new ArrayList<>(cheminOptimal.entrySet());
            Collections.reverse(entries);
            for (Map.Entry<Case, Double> entry : entries) {
                cheminOptimalInverse.put(entry.getKey(), entry.getValue());
            }
            return cheminOptimalInverse;
    }
    /**
     * Calcule le chemin le plus court entre la position actuelle du robot et une destination donnée
     * en utilisant l'algorithme de Dijkstra.
     *
     * @param carte La carte où se déplace le robot.
     * @param robot L'instance de Robot se déplaçant sur la carte.
     * @param destination La case de destination.
     * @return Une Map contenant les cases du chemin optimal et leurs coûts associés,
     *         ou null si aucun chemin n'est trouvé.
     */
     @Override    
    public Map<Case, Double> calculerChemin(Carte carte, Robot robot, Case destination) {
            
            Case source = robot.getPosition();
            // HashMap pour stocker les durées minimales depuis la source
            Map<Case, Double> durees = new HashMap<>();
            durees.put(source, 0.0);
    
            // File de priorité pour explorer les cases selon leur durée estimée
            PriorityQueue<Case> queue = new PriorityQueue<>(Comparator.comparingDouble(c -> durees.getOrDefault(c, Double.MAX_VALUE)));
            queue.add(source);
    
            // HashMap pour stocker les prédecesseurs et reconstruire le chemin
            Map<Case, Case> predecesseurs = new HashMap<>();
    
            // Ensemble des cases déjà visitées
            Set<Case> visitees = new HashSet<>();
    
            while (!queue.isEmpty()) {
                Case courant = queue.poll();
                // Si on arrive à la destination, on reconstruit le chemin
                if (courant.equals(destination)) {
                   return reconstruireChemin(predecesseurs,durees, destination);
                }
    
                if (visitees.contains(courant)) {
                    continue;
                }
                visitees.add(courant);
                // Parcourir les voisins
                
                for (Map.Entry<Case, Double> voisinEntry : robot.calculerTempsVoisin(carte, courant).entrySet()) {
                    Case voisin = voisinEntry.getKey();
                    double coutDeplacement = voisinEntry.getValue();
                    
                    
    
                    if (visitees.contains(voisin)) {
                        continue;
                    }
    
                    // Calculer la nouvelle durée si on passe par la case actuelle
                    double nouvelleDuree = durees.getOrDefault(courant, Double.MAX_VALUE) + coutDeplacement;
    
                    // Si c'est une meilleure durée ou si ce voisin n'a pas encore été visité
                    if (nouvelleDuree < durees.getOrDefault(voisin, Double.MAX_VALUE)) {
                        durees.put(voisin, nouvelleDuree);
                        predecesseurs.put(voisin, courant);
                        queue.add(voisin);
                        
                    }
                }
                    
            }
                
                return null;
                
            }

        }
                
                
            


    
       

    

    


