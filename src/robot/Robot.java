package src.robot;
import src.carte.*;
import src.incendie.Incendie;
import src.Evenement.*;
import src.Simulation.Simulateur;

import java.util.*;

/**
 * La classe {@code Robot} représente un robot dans une simulation d'intervention
 * sur des incendies. Le robot est capable de se déplacer, d'éteindre des incendies,
 * et de remplir son réservoir d'eau. Chaque robot possède des caractéristiques
 * spécifiques telles que sa vitesse, sa capacité de réservoir, et son temps 
 * nécessaire pour effectuer diverses actions.
 * 
 * Les robots peuvent être spécialisés (par exemple, drones, robots à roues, robots 
 * chenillés) et ont des comportements spécifiques en fonction du type de terrain.
 */

public abstract class Robot {
    private Case position ;
    private double vitesse;
    private double reservoirEau;
    private double tempsRemplissage;
    private double volumeVerseParIntervention;
    private double tempsIntervention ;
    private boolean disponible = true ;
    private double TempsCourant;
    private Simulateur simulateur;


    public Robot(Case position,double vitesse,double reservoirEau, double tempsRemplissage ,double volumeVerseParIntervention, double tempsIntervention, boolean disponible){
        this.position=position;
        this.vitesse=vitesse;
        this.reservoirEau=reservoirEau;
        this.tempsRemplissage=tempsRemplissage;
        this.volumeVerseParIntervention=volumeVerseParIntervention;
        this.tempsIntervention=tempsIntervention;
        this.disponible = disponible ;
        
    }
    public Robot(Case position,double vitesse,double reservoirEau, double tempsRemplissage ,double volumeVerseParIntervention, double tempsIntervention, boolean disponible,Simulateur simulateur){
        this.position=position;
        this.vitesse=vitesse;
        this.reservoirEau=reservoirEau;
        this.tempsRemplissage=tempsRemplissage;
        this.volumeVerseParIntervention=volumeVerseParIntervention;
        this.tempsIntervention=tempsIntervention;
        this.disponible = disponible ;
        this.simulateur=simulateur;
    }
    public Robot(Case position,double vitesse){
        this.position=position;
        this.vitesse=vitesse;
    }
    public Case getPosition(){
        return this.position;
    }
    public void setPosition(Case position){
        this.position=position;
    }
    public double getVitesse(){
        return this.vitesse;
    }
    public void setVitesse(double vitesse){
        this.vitesse =vitesse;
    }
    public double getReservoirEau(){
        return this.reservoirEau;
    }
    public void setReservoirEau(double reservoirEau){
        this.reservoirEau=reservoirEau;
    }
    public void setTempsRemplissage(double tempsRemplissage){
        this.tempsRemplissage=tempsRemplissage;
    }
    public void setVolumeVerseeParIntervention(double volumeVerseParIntervention){
        this.volumeVerseParIntervention=volumeVerseParIntervention;
    }
    public void setTempsTintervention(double tempsIntervention){
        this.tempsIntervention=tempsIntervention;
    }
    public void setEstDisponible(boolean disponible){
        this.disponible=disponible;
    }
    public double getTempsRemplissage(){
        return this.tempsRemplissage ;
    }
    public double getVolumeVerseParIntervention(){
        return this.volumeVerseParIntervention ;
    }
    public double getTempsIntervention(){
        return this.tempsIntervention ;
    }
    public void deverserEau(double vol){
        this.reservoirEau-=vol;
    } 
    public boolean estDisponible(){
        return this.disponible;
    }
    public void setTempsCourant(double TempsCourant){
        this.TempsCourant=TempsCourant;
    }
    public double getTempsCourant(){
        return this.TempsCourant;
    }
    public abstract boolean peutSeDeplacer(Carte carte, Case source, Direction direction);

    public void remplirReservoir(Carte carte, double date,Simulateur simulateur) {
        if (this.getReservoirEau() > 0) {
            System.out.println("Le réservoir n'est pas vide!");
            return;
        }
        this.disponible = false ;
        Queue<Case> file = new LinkedList<>();
        Set<Case> visitees = new HashSet<>();
        file.add(this.getPosition());
        visitees.add(this.getPosition());
        Case caseEau = null;
        Case voisineEau = null;
        // Recherche en largeur pour trouver l'eau
        while (!file.isEmpty()) {
            Case current = file.poll();
            // Vérifier si on a trouvé une case d'eau
            if (current.getNatureTerrain() == NatureTerrain.EAU) {
                caseEau = current;
                break;
            }
            // Ajouter les voisins non visités à la file
            for (Direction direction : Direction.values()) {
                if (carte.voisinExiste(current, direction)) {
                    Case voisin = carte.getVoisin(current, direction);
                    if (!visitees.contains(voisin)) {
                        voisineEau = current;
                        file.add(voisin);
                        visitees.add(voisin);
                    }
                }
            }
        }
        // Si aucune case d'eau n'a été trouvée
        if (caseEau == null) {
            voisineEau = null;
            System.out.println("Aucune case d'eau accessible!");
            return;
        }   
        CalculateurDijkstra calculateur = new CalculateurDijkstra();     
        Case remplissageReservoir = (this instanceof Drone) ? caseEau : voisineEau;
        Map<Case, Double> cheminOptimal = calculateur.calculerChemin(carte, this, remplissageReservoir);
        DeplacementRobot deplacement;
        if(cheminOptimal==null){return ;}
        double temps=date;
            for (Map.Entry<Case, Double> entry : cheminOptimal.entrySet()) {
                Case prochaineCase =entry.getKey();
                // long date = Math.round(entry.getValue()*10000);
                deplacement = new DeplacementRobot(temps, carte, this, prochaineCase);
                temps= temps + carte.getTailleCases()/(this.getVitesse());
                this.setTempsCourant(temps);
                simulateur.ajouterEvenement(deplacement);
            }
            
        
        // Remplir le réservoir selon le type de robot
        // Les robots terrestres se remplissent à côté d’une case en eau, alors que les drônes se remplissent sur une case contenant de l’eau.
        if (this instanceof Drone) {
            this.setReservoirEau(10000);
        } else if (this instanceof RobotRoue) {
            this.setReservoirEau(5000);
        } else if (this instanceof RobotChenilles) {
            this.setReservoirEau(2000);
        }
        
        System.out.println("Le réservoir a été rempli!");
        this.disponible = true;
    }
    @Override
    public String toString(){
        String res="position: "+this.position.toString()+ " ";
        res+= "sa vitesse sur ce terrain est :" +this.getVitesse()+" ";
        res+="son reservoir d'eau est remplie de "+ this.reservoirEau+"l";
        return res;

    }
    public abstract double getVitesseTerrain(NatureTerrain terrain);
    public Map<Case, Double> calculerTempsVoisin(Carte carte, Case source){
        Map<Case, Double> casesVoisinMap = new HashMap<>();
        Case caseVoisin;
        for(Direction dir: Direction.values()){
            if (carte == null || source == null) {
                System.out.println("Carte or source is null in calculerTempsVoisin.");
                continue;
            }
                if(this.peutSeDeplacer(carte, source, dir)){
                caseVoisin = carte.getVoisin(source, dir);
                casesVoisinMap.put(caseVoisin, 1/(carte.getTailleCases()*((this.getVitesseTerrain(source.getNatureTerrain()) + this.getVitesseTerrain(caseVoisin.getNatureTerrain()))/2)));
                }
            }
        
        return casesVoisinMap;
    }
    public double calculerTemps(Carte carte, Case destination){
        CalculateurDijkstra calculateur = new CalculateurDijkstra();
        Map<Case, Double> chemin = calculateur.calculerChemin(carte, this, destination);
        if(chemin==null){System.out.println("destination non accessible"); return Integer.MAX_VALUE;}
        double tempsParcourue = 0.0;
        for(double cout: chemin.values()){
            tempsParcourue += cout;
        }
        return tempsParcourue;

    }
    public void recevoirOrdre(Carte carte, Incendie incendie, double date){
        if (this.disponible == true ){

            //verifier que la destination est accessible
            DeplacementRobot deplacement = new DeplacementRobot(date, carte, this, incendie.getPosition());
            if(!deplacement.estAccessible()){
                System.out.println("Robot n'a pas accès à l'incendie!" + incendie);
            }

            this.disponible = false; 
            System.out.println("Robot accepte la mission pour éteindre l'incendie:" + incendie);
            
        }
    }
    public List<DeplacementRobot> seDeplacerVersIncendie(Carte carte, Case incendie, double date){
        List<DeplacementRobot> liste_deplacement=new ArrayList<>();
        this.disponible = false ;
        CalculateurDijkstra calculateur =new CalculateurDijkstra();
        Map<Case, Double> cheminOptimal = calculateur.calculerChemin(carte, this, incendie);
        DeplacementRobot deplacement;
        double temps=date;
            
            if(cheminOptimal==null){return null;}
            for (Map.Entry<Case, Double> entry : cheminOptimal.entrySet()) {
                Case prochaineCase =entry.getKey();
                deplacement = new DeplacementRobot(temps, carte, this, prochaineCase);
                temps+=carte.getTailleCases()/this.getVitesse();
                liste_deplacement.add(deplacement);
                this.setTempsCourant(temps);
                        }
            
        return liste_deplacement;
    }
    public abstract Robot clone();
}