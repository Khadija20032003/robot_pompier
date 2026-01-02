package src.incendie;

import src.carte.Case;

/**
 * La classe {@code Incendie} représente un incendie dans une simulation,
 * défini par sa position, la quantité d'eau nécessaire pour l'éteindre,
 * et son état de traitement.
 */
public class Incendie {

    /**
     * La position de l'incendie sur la carte.
     */
    private Case position;

    /**
     * La quantité d'eau (en litres) nécessaire pour éteindre l'incendie.
     */
    private double Nb_litres_pour_eteindre;

    /**
     * Indique si l'incendie est actuellement traité ou non.
     */
    private boolean EstTraite = false;

    /**
     * Constructeur pour initialiser un incendie avec une position et une quantité
     * d'eau nécessaire pour l'éteindre.
     * 
     * @param position                La position de l'incendie sur la carte.
     * @param Nb_litres_pour_eteindre La quantité d'eau nécessaire pour éteindre
     *                                 l'incendie.
     */
    public Incendie(Case position, double Nb_litres_pour_eteindre) {
        this.position = position;
        this.Nb_litres_pour_eteindre = Nb_litres_pour_eteindre;
    }

    /**
     * Retourne la position de l'incendie.
     * 
     * @return La case où se trouve l'incendie.
     */
    public Case getPosition() {
        return this.position;
    }

    /**
     * Définit la quantité d'eau nécessaire pour éteindre l'incendie.
     * 
     * @param Nb_litres_pour_eteindre La nouvelle quantité d'eau nécessaire.
     */
    public void setNb_litres_pour_eteindre(double Nb_litres_pour_eteindre) {
        this.Nb_litres_pour_eteindre = Nb_litres_pour_eteindre;
    }

    /**
     * Retourne la quantité d'eau nécessaire pour éteindre l'incendie.
     * 
     * @return La quantité d'eau en litres.
     */
    public double getNb_litres_pour_eteindre() {
        return this.Nb_litres_pour_eteindre;
    }

    /**
     * Réduit la quantité d'eau nécessaire pour éteindre l'incendie.
     * 
     * @param volume_verse Le volume d'eau versé pour éteindre l'incendie.
     */
    public void decrementer(double volume_verse) {
        this.Nb_litres_pour_eteindre -= volume_verse;
    }

    /**
     * Définit l'état de traitement de l'incendie.
     * 
     * @param EstTraite {@code true} si l'incendie est en cours de traitement ou
     *                  éteint, {@code false} sinon.
     */
    public void setEstTraite(boolean EstTraite) {
        this.EstTraite = EstTraite;
    }

    /**
     * Retourne l'état de traitement de l'incendie.
     * 
     * @return {@code true} si l'incendie est traité, {@code false} sinon.
     */
    public boolean getEstTraite() {
        return this.EstTraite;
    }

    /**
     * Retourne une copie de cet incendie.
     * 
     * @return Une nouvelle instance de {@code Incendie} avec les mêmes attributs.
     */
    public Incendie clone() {
        return new Incendie(this.position, this.Nb_litres_pour_eteindre);
    }

    /**
     * Retourne une représentation textuelle de l'incendie, incluant sa position et
     * la quantité d'eau nécessaire pour l'éteindre.
     * 
     * @return Une chaîne décrivant l'incendie.
     */
    @Override
    public String toString() {
        return "position: " + this.position.toString() + ", nombre de litres pour éteindre l'incendie: "
                + this.Nb_litres_pour_eteindre;
    }
}
