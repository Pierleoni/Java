package cartoleria;

public class Penna extends Prodotto {
	
	
	private String colore; 
	
	public Penna(String marca, String modello, double costo, double prezzoVendita, String colore) {
		super(marca, costo, prezzoVendita, modello);
		
		this.colore = colore; 
	}

	public String getColore() {
		return colore;
	}

	public void setColore(String colore) {
		this.colore = colore;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString() + "modello: " + colore;
	}
	
	

	
	
	
	
	
	
	}
