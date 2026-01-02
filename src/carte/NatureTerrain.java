package src.carte;

/**
 * L'énumération {@code NatureTerrain} représente les différents types de terrains
 * pouvant être présents sur une carte.
 */
public enum NatureTerrain {

    /**
     * Terrain recouvert d'eau.
     */
    EAU,

    /**
     * Terrain recouvert de forêt.
     */
    FORET,

    /**
     * Terrain rocheux, difficile d'accès.
     */
    ROCHE,

    /**
     * Terrain libre, accessible et sans obstacle.
     */
    TERRAIN_LIBRE,

    /**
     * Terrain avec des habitations.
     */
    HABITAT;
}
