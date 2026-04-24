package cartoleria;

public class Gomme extends Prodotto {
	private String dimensione; 
	private String forma;
	public Gomme(String marca, double costo, double prezzoVendita, String modello, String dimensione, String forma) {
		super(marca, costo, prezzoVendita, modello);
		this.dimensione = dimensione; 
		this.forma = forma; 
		
	}
	public String getDimensione() {
		return dimensione;
	}
	public void setDimensione(String dimensione) {
		this.dimensione = dimensione;
	}
	public String getForma() {
		return forma;
	}
	public void setForma(String forma) {
		this.forma = forma;
	}
	
	
	
	
	
	
}
