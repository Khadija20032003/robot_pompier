package src.robot;

import src.carte.*;

public class RobotChenilles extends Robot {

    public RobotChenilles(Case position, double vitesse){
        super(position, vitesse);
        this.setReservoirEau(2000);
        this.setVolumeVerseeParIntervention(100);
        this.setTempsRemplissage(10*60);
        this.setTempsTintervention(8);
        this.setEstDisponible(true);
    }

    public RobotChenilles (Case position, double vitesse, double reservoirEau, double tempsRemplissage, double volumeVerseParIntervention, double tempsIntervention, boolean disponible){
        super(position, 60, 2000, 10*60, 100, 8, true);
    }

    @Override
    public double getVitesseTerrain(NatureTerrain terrain){
        return terrain == NatureTerrain.FORET ? this.getVitesse() / 2 : this.getVitesse();
    }

    @Override
    public boolean peutSeDeplacer(Carte carte, Case source, Direction direction){
        if (carte.voisinExiste(source, direction)) {
            Case voisin = carte.getVoisin(source, direction);
            return voisin.getNatureTerrain() != NatureTerrain.EAU && voisin.getNatureTerrain() != NatureTerrain.ROCHE;
        }
        return false;
    }

    @Override
    public RobotChenilles clone(){
        return new RobotChenilles(this.getPosition(), this.getVitesse());
    }
}
