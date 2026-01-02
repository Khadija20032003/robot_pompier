package src.Evenement;

import src.robot.Robot;

/**
 * La classe {@code RobotDisponible} représente un événement qui rend un robot
 * disponible après qu'il ait terminé une action, comme un remplissage ou une intervention.
 */
public class RobotDisponible extends Evenement {

    /**
     * Le robot qui sera marqué comme disponible.
     */
    private Robot robot;

    /**
     * Constructeur pour initialiser un événement rendant un robot disponible.
     * 
     * @param date  La date à laquelle le robot devient disponible.
     * @param robot Le robot concerné par l'événement.
     */
    public RobotDisponible(double date, Robot robot) {
        super(date);
        this.robot = robot;
    }

    /**
     * Exécute l'événement en marquant le robot comme disponible.
     * Cette méthode est appelée lorsque l'événement est déclenché dans le simulateur.
     */
    @Override
    public void execute() {
        robot.setEstDisponible(true);
    }

    /**
     * Retourne une copie de cet événement.
     * 
     * @return Une nouvelle instance de {@code RobotDisponible} avec les mêmes attributs.
     */
    @Override
    public RobotDisponible clone() {
        return new RobotDisponible(getDate(), robot);
    }
}
