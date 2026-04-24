package politicheDiSconto;

public class Prodotto {
	private String nome; 
	private int quantita; 
	private double prezzoUnitario;
	public Prodotto(String nome, int quantita, double prezzoUnitario) {
		
		this.nome = nome;
		this.quantita = quantita;
		this.prezzoUnitario = prezzoUnitario;
	}
	public String getNome() {
		return nome;
	}
	public int getQuantita() {
		return quantita;
	}
	public double getPrezzoUnitario() {
		return prezzoUnitario;
	}
	
	
	public void setPrezzoUnitario(double prezzoUnitario) {
		this.prezzoUnitario = prezzoUnitario;
	}
	@Override
	public String toString() {
		return " Nome : " + getNome() + ", Quantità : " + getQuantita()
				+ ", Prezzo unitario : " + getPrezzoUnitario();
	} 
	
	
	
}
