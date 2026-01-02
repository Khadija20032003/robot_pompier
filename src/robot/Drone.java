package src.robot;
import src.carte.*;


/**
 * La classe {@code Drone} représente un robot de type drone.
 */

public class Drone extends Robot {

    public Drone(Case position,double vitesse,double reservoirEau, double tempsRemplissage ,double volumeVerseParIntervention, double tempsIntervention, boolean disponible){
        super(position, 100 , 10000 , 30*60 , 10000 , 30 , true);

    }
    public Drone(Case position ,double vitesse){
        super(position, 100);
        this.setReservoirEau(10000);
        this.setVolumeVerseeParIntervention(10000);
        this.setTempsRemplissage(30*60);
        this.setTempsTintervention(30);
        this.setEstDisponible(true);
    }

    @Override
    public double getVitesseTerrain(NatureTerrain terrain){
        return this.getVitesse();
    }


    @Override
    public boolean peutSeDeplacer(Carte carte, Case source, Direction direction){
        if (carte.voisinExiste(source, direction)) return true;
        return false;
    }
    public Drone clone(){
        return new Drone(this.getPosition(), this.getVitesse());
    }
 
    
}