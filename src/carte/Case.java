package src.carte;

import java.util.Objects;

/**
 * La classe {@code Case} représente une case individuelle sur une carte, définie par sa position
 * (ligne et colonne) et par la nature de son terrain.
 */
public class Case {

    /**
     * La ligne où se situe cette case sur la carte.
     */
    private final int ligne;

    /**
     * La colonne où se situe cette case sur la carte.
     */
    private final int colonne;

    /**
     * La nature du terrain de cette case.
     */
    private final NatureTerrain natureTerrain;

    /**
     * Constructeur pour initialiser une case avec sa position et la nature de son terrain.
     * 
     * @param ligne          La ligne de la case.
     * @param colonne        La colonne de la case.
     * @param natureTerrain  La nature du terrain de la case.
     */
    public Case(int ligne, int colonne, NatureTerrain natureTerrain) {
        this.ligne = ligne;
        this.colonne = colonne;
        this.natureTerrain = natureTerrain;
    }

    /**
     * Retourne la ligne de la case.
     * 
     * @return La ligne de cette case.
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne la colonne de la case.
     * 
     * @return La colonne de cette case.
     */
    public int getColonne() {
        return colonne;
    }

    /**
     * Retourne la nature du terrain de la case.
     * 
     * @return La nature du terrain.
     */
    public NatureTerrain getNatureTerrain() {
        return natureTerrain;
    }

    /**
     * Crée une copie de l'instance actuelle de la case.
     * 
     * @return Une nouvelle instance de {@code Case} avec les mêmes propriétés.
     */
    public Case copie() {
        return new Case(ligne, colonne, natureTerrain);
    }

    /**
     * Vérifie si deux cases sont égales. Deux cases sont considérées égales
     * si elles ont les mêmes coordonnées (ligne et colonne).
     * 
     * @param o L'objet à comparer avec cette case.
     * @return {@code true} si les cases ont les mêmes coordonnées, sinon {@code false}.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Case otherCase = (Case) o;
        return ligne == otherCase.ligne && colonne == otherCase.colonne;
    }

    /**
     * Retourne le code de hachage de la case, basé sur ses coordonnées.
     * 
     * @return Le code de hachage de cette case.
     */
    @Override
    public int hashCode() {
        return Objects.hash(ligne, colonne);
    }

    /**
     * Retourne une représentation textuelle de la case, incluant ses coordonnées
     * et la nature de son terrain.
     * 
     * @return Une chaîne de caractères représentant la case.
     */
    @Override
    public String toString() {
        return "Case: [Ligne: " + ligne + ", Colonne: " + colonne + ", Terrain: " + natureTerrain + "]";
    }
}
