package ma.project.entities;

public class Client extends {
	private int id ;
	private String nom ;
	private String email;
	private int telephone;
	public Client(int id , String nom, String email , int telephone ) {
		this.id=id;
		this.nom = nom ;
		this.email=email;
		this.telephone=telephone;
	}
    @Override
    public double calculerCout(int nbJours)
}
