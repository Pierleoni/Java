package cartoleria;

public class Prodotto {
	private String marca; 
	
	private double costo; 
	private double prezzoVendita;
	private String modello; 
	
	
	
	public Prodotto(String marca,  double costo, double prezzoVendita, String modello) {
		
		this.marca = marca;
		
		this.costo = costo;
		this.prezzoVendita = prezzoVendita;
		this.modello = modello; 
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	
	public double getCosto() {
		return costo;
	}
	public void setCosto(double costo) {
		this.costo = costo;
	}
	public double getPrezzoVendita() {
		return prezzoVendita;
	}
	
	
	
	public String getModello() {
		return modello;
	}
	public void setModello(String modello) {
		this.modello = modello;
	}
	@Override
	public String toString() {
		return "Prodotto :{ marca : " + marca + ", modello : " + modello + ", costo : " + costo + ", prezzoVendita : "
				+ prezzoVendita + "}";
	} 
	
	
	
}
