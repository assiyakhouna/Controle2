package ma.project.entities;

public abstract class Vehicule {
	protected int id;
	protected  String marque;
	protected String immatriculation;
	protected double Tarifjournalier;
	protected boolean disponible ;
	public Vehicule ( int id , String marque , double Tarifjournalier) {
		this.id = id ;
		this.marque= marque;
		this.Tarifjournalier= Tarifjournalier ;
	}
    public abstract double calculerCout( int nbJours){
    	
    	return nbjours ;
    }
    public abstract String afficherDetails() {
    	
    }
}
