package museo;

public class Statue extends Opera {
	private String materiale; 
	private double altezza;
	public Statue(int id, String titolo, String autore, String statoOpera ,String materiale, double altezza) {
		super(id, titolo, autore, statoOpera);
		this.materiale = materiale;
		this.altezza = altezza;
	}
	public String getMateriale() {
		return materiale;
	}
	public double getAltezza() {
		return altezza;
	}
	@Override
	public String toString() {
		return "Statue :{ getMateriale() : " + getMateriale() + ", getAltezza() : " + getAltezza() + ", getId() : "
				+ getId() + ", getTitolo() : " + getTitolo() + ", getAutore() : " + getAutore() + "}";
	} 
	
	
}
