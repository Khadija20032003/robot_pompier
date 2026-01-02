package src.carte;

/**
 * La classe {@code Carte} représente une carte composée de cases, avec des dimensions définies 
 * et une taille pour chaque case. Elle fournit des méthodes pour manipuler et accéder aux cases 
 * et pour vérifier l'existence des voisins.
 */
public class Carte {

    /**
     * La taille (en pixels, unités, etc.) de chaque case de la carte.
     */
    private int tailleCases;

    /**
     * Tableau bidimensionnel représentant les cases de la carte.
     */
    private Case[][] carte;

    /**
     * Constructeur de la classe {@code Carte} pour initialiser une carte vide avec des dimensions et une taille de cases spécifiées.
     * 
     * @param nbLignes    Nombre de lignes de la carte.
     * @param nbColonnes  Nombre de colonnes de la carte.
     * @param tailleCases Taille de chaque case.
     */
    public Carte(int nbLignes, int nbColonnes, int tailleCases) {
        this.carte = new Case[nbLignes][nbColonnes];
        this.tailleCases = tailleCases;
    }

    /**
     * Constructeur de copie pour créer une nouvelle carte à partir d'une autre.
     * 
     * @param autreCarte La carte à copier.
     */
    public Carte(Carte autreCarte) {
        this(autreCarte.getNbLignes(), autreCarte.getNbColonnes(), autreCarte.getTailleCases());
        for (int i = 0; i < autreCarte.getNbLignes(); i++) {
            for (int j = 0; j < autreCarte.getNbColonnes(); j++) {
                this.carte[i][j] = autreCarte.getCase(i, j).copie();
            }
        }
    }

    /**
     * Retourne le nombre de lignes de la carte.
     * 
     * @return Nombre de lignes.
     */
    public int getNbLignes() {
        return carte.length;
    }

    /**
     * Retourne le nombre de colonnes de la carte.
     * 
     * @return Nombre de colonnes.
     */
    public int getNbColonnes() {
        return carte[0].length;
    }

    /**
     * Retourne la taille des cases de la carte.
     * 
     * @return Taille des cases.
     */
    public int getTailleCases() {
        return this.tailleCases;
    }

    /**
     * Définit une nouvelle taille pour les cases de la carte.
     * 
     * @param tailleCases Nouvelle taille des cases.
     */
    public void setTailleCases(int tailleCases) {
        this.tailleCases = tailleCases;
    }

    /**
     * Retourne la case située à une position spécifique.
     * 
     * @param lig Ligne de la case.
     * @param col Colonne de la case.
     * @return La case demandée.
     * @throws IllegalArgumentException Si la position est hors des limites de la carte.
     */
    public Case getCase(int lig, int col) {
        if (lig < 0 || lig >= getNbLignes() || col < 0 || col >= getNbColonnes()) {
            throw new IllegalArgumentException("Position de case hors limites de la carte");
        }
        return carte[lig][col];
    }

    /**
     * Ajoute une nouvelle case à la carte.
     * 
     * @param nouvelleCase La case à ajouter.
     * @throws IllegalArgumentException Si la position est invalide ou si la case est null.
     */
    public void addCase(Case nouvelleCase) {
        int lig = nouvelleCase.getLigne();
        int col = nouvelleCase.getColonne();
        if (lig < 0 || col < 0 || lig >= getNbLignes() || col >= getNbColonnes() || nouvelleCase == null) {
            throw new IllegalArgumentException("Position de case invalide");
        }
        this.carte[lig][col] = nouvelleCase;
    }

    /**
     * Vérifie si un voisin existe dans une direction donnée à partir d'une case source.
     * 
     * @param src La case source.
     * @param dir La direction à vérifier.
     * @return {@code true} si un voisin existe, {@code false} sinon.
     */
    public boolean voisinExiste(Case src, Direction dir) {
        int lig = src.getLigne(), col = src.getColonne();
        return switch (dir) {
            case NORD -> lig - 1 >= 0;
            case SUD -> lig + 1 < getNbLignes();
            case OUEST -> col - 1 >= 0;
            case EST -> col + 1 < getNbColonnes();
            default -> false;
        };
    }

    /**
     * Retourne la case voisine dans une direction donnée, ou null si le voisin n'existe pas.
     * 
     * @param src La case source.
     * @param dir La direction du voisin.
     * @return La case voisine ou null si elle n'existe pas.
     */
    public Case getVoisin(Case src, Direction dir) {
        if (!voisinExiste(src, dir)) return null;
        return switch (dir) {
            case NORD -> carte[src.getLigne() - 1][src.getColonne()];
            case SUD -> carte[src.getLigne() + 1][src.getColonne()];
            case OUEST -> carte[src.getLigne()][src.getColonne() - 1];
            case EST -> carte[src.getLigne()][src.getColonne() + 1];
            default -> null;
        };
    }

    /**
     * Remplace une case à une position spécifique par une nouvelle case.
     * 
     * @param ligne        Ligne de la case.
     * @param colonne      Colonne de la case.
     * @param nouvelleCase La nouvelle case à placer.
     * @throws IllegalArgumentException Si la position est hors limites.
     */
    public void setCase(int ligne, int colonne, Case nouvelleCase) {
        if (ligne >= 0 && ligne < getNbLignes() && colonne >= 0 && colonne < getNbColonnes()) {
            carte[ligne][colonne] = nouvelleCase;
        } else {
            throw new IllegalArgumentException("Position de case invalide : hors limites de la carte.");
        }
    }

    /**
     * Retourne une copie de la carte.
     * 
     * @return Une nouvelle carte identique à celle-ci.
     */
    public Carte copie() {
        return new Carte(this);
    }

    /**
     * Retourne une représentation textuelle de la carte.
     * 
     * @return Une chaîne décrivant la carte.
     */
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder("La carte:\nTaille des cases: " + tailleCases + "\nListe des cases:\n");
        for (int i = 0; i < getNbLignes(); i++) {
            res.append("[");
            for (int j = 0; j < getNbColonnes(); j++) {
                res.append(carte[i][j].toString()).append(", ");
            }
            res.append("]\n");
        }
        return res.toString();
    }
}
