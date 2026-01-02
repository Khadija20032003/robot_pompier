package src.robot;
import src.carte.*;

public class RobotPattes extends Robot {

    public RobotPattes(Case position, double vitesse){
        super(position, vitesse);
        this.setReservoirEau(Integer.MAX_VALUE);
        this.setVolumeVerseeParIntervention(10);
        this.setTempsRemplissage(0);
        this.setTempsTintervention(1*60);
        this.setEstDisponible(true);
    }

    public RobotPattes(Case position, double vitesse, double reservoirEau, double tempsRemplissage, double volumeVerseParIntervention, double tempsIntervention, boolean disponible){
        super(position, 30, Integer.MAX_VALUE, 0, 10, 1, true);
    }

    @Override
    public boolean peutSeDeplacer(Carte carte, Case source, Direction direction){
        if (carte.voisinExiste(source, direction)) {
            Case voisin = carte.getVoisin(source, direction);
            if (voisin.getNatureTerrain() == NatureTerrain.EAU) return false;
            if (source.getNatureTerrain() == NatureTerrain.ROCHE) {
                this.setVitesse(10);
            }
            return true;
        }
        return false;
    }

    @Override
    public double getVitesseTerrain(NatureTerrain terrain){
        return terrain == NatureTerrain.ROCHE ? 10 : this.getVitesse();
    }

    @Override
    public RobotPattes clone(){
        return new RobotPattes(this.getPosition(), this.getVitesse());
    }
}
