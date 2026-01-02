package src.Evenement;

import gui.*;
import java.awt.Color;

/**
 * La classe {@code EvenementMessage} représente un événement affichant un message
 * sur une interface graphique à une date donnée.
 */
public class EvenementMessage extends Evenement {

    /**
     * Le message à afficher.
     */
    private String message;

    /**
     * L'interface graphique sur laquelle le message sera affiché.
     */
    private GUISimulator gui;

    /**
     * Constructeur pour initialiser un événement d'affichage de message.
     * 
     * @param date    La date à laquelle le message sera affiché.
     * @param message Le message à afficher.
     * @param gui     L'interface graphique où afficher le message.
     */
    public EvenementMessage(double date, String message, GUISimulator gui) {
        super(date);
        this.message = message;
        this.gui = gui;
    }

    /**
     * Exécute l'événement en affichant le message sur l'interface graphique.
     * Le message est affiché sous forme de texte à une position verticale
     * relative à la date de l'événement.
     */
    @Override
    public void execute() {
        gui.addGraphicalElement(new Text(100, 100 + (int)getDate() * 20, Color.BLACK, message));
    }

    /**
     * Retourne une copie de cet événement.
     * 
     * @return Une nouvelle instance de {@code EvenementMessage} avec les mêmes attributs.
     */
    @Override
    public Evenement clone() {
        EvenementMessage evenemMessage = new EvenementMessage(this.getDate(), this.message, this.gui);
        return evenemMessage;
    }
}
