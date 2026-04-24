package designPattern.factoryMethod;

public class Libro implements Prodotto {

	private String titolo;
	private double costo, prezzo;
	
	public Libro() {
		// TODO Auto-generated constructor stub
	}
	
	
	public Libro(String titolo, double costo, double prezzo) {
		super();
		this.titolo = titolo;
		this.costo = costo;
		this.prezzo = prezzo;
	}


	@Override
	public double getCosto() {
		return costo;
	}

	@Override
	public double getPrezzo() {
		return prezzo;
	}


	@Override
	public String toString() {
		return "Libro [titolo=" + titolo + ", costo=" + costo + ", prezzo=" + prezzo + "]";
	}

	
}
