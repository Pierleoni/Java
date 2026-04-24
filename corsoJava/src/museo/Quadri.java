package museo;

public class Quadri extends Opera {
	private String tecnicaUsata;

	public Quadri(int id, String titolo, String autore, String statoOpera ,String tecnicaUsata) {
		super(id, titolo, autore, statoOpera);
		this.tecnicaUsata = tecnicaUsata;
	}

	public String getTecnicaUsata() {
		return tecnicaUsata;
	}

	public void setTecnicaUsata(String tecnicaUsata) {
		this.tecnicaUsata = tecnicaUsata;
	}

	@Override
	public String toString() {
		return "Quadri :{ getTecnicaUsata() : " + getTecnicaUsata() + ", getId() : " + getId() + ", getTitolo() : "
				+ getTitolo() + ", getAutore() : " + getAutore() + "}";
	} 
	
	
}
