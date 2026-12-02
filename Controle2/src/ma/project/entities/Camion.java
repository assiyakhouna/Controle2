package ma.project.entities;

public class Camion extends Vehicule{
	private double charge ;
	public Camion (double charge) {
		this.charge= charge;
	
	}
	@Override 
	public double calculerCout(int nbJours)

}
