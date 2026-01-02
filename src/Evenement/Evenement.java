package src.Evenement;

/**
 * La classe abstraite {@code Evenement} représente un événement générique dans la simulation.
 * Chaque événement a une date d'exécution et peut être comparé à d'autres événements
 * pour déterminer leur ordre dans une file de priorité.
 */
public abstract class Evenement implements Comparable<Evenement> {

    /**
     * La date à laquelle l'événement doit être exécuté.
     */
    private double date;

    /**
     * Constructeur pour initialiser un événement avec une date donnée.
     * 
     * @param date La date à laquelle l'événement doit être exécuté.
     */
    public Evenement(double date) {
        this.date = date;
    }

    /**
     * Retourne la date d'exécution de l'événement.
     * 
     * @return La date de l'événement.
     */
    public double getDate() {
        return date;
    }

    /**
     * Compare cet événement avec un autre en fonction de leurs dates d'exécution.
     * 
     * @param other L'autre événement à comparer.
     * @return Un entier négatif, zéro, ou un entier positif si cet événement
     *         est respectivement antérieur, simultané ou postérieur à l'autre événement.
     */
    @Override
    public int compareTo(Evenement other) {
        return Double.compare(this.date, other.date); // Compare les dates
    }

    /**
     * Méthode abstraite à implémenter pour exécuter l'événement.
     * Chaque sous-classe doit définir le comportement spécifique de l'exécution.
     */
    public abstract void execute();

    /**
     * Méthode abstraite pour cloner l'événement.
     * Chaque sous-classe doit fournir une implémentation pour créer une copie de l'événement.
     * 
     * @return Une copie de l'événement.
     */
    public abstract Evenement clone();
}
