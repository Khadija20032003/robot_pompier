package src.robot;
import src.carte.*;

public class RobotRoue extends Robot {

    public RobotRoue(Case position, double vitesse){
        super(position, vitesse);
        this.setReservoirEau(5000);
        this.setVolumeVerseeParIntervention(100);
        this.setTempsRemplissage(10*60);
        this.setTempsTintervention(5);
        this.setEstDisponible(true);
    }

    public RobotRoue(Case position, double vitesse, double reservoirEau, double tempsRemplissage, double volumeVerseParIntervention, double tempsIntervention, boolean disponible){
        super(position, 80, 5000, 10, 100, 5, true);
    }

    @Override
    public double getVitesseTerrain(NatureTerrain terrain) {
        return this.getVitesse();
    }

    @Override
    public boolean peutSeDeplacer(Carte carte, Case source, Direction direction) {
        if (carte.voisinExiste(source, direction)) {
            Case voisin = carte.getVoisin(source, direction);
            return voisin != null && (voisin.getNatureTerrain() == NatureTerrain.TERRAIN_LIBRE || voisin.getNatureTerrain() == NatureTerrain.HABITAT);
        }
        return false;
    }

    @Override
    public RobotRoue clone() {
        return new RobotRoue(this.getPosition(), this.getVitesse());
    }
}
