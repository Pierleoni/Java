package designPattern.factoryMethod;

public class TShirt implements Prodotto {

	private String taglia;
	private double costo, prezzo;
	
	public TShirt() {
		// TODO Auto-generated constructor stub
	}
	
	
	public TShirt(double costo, double prezzo, String taglia) {
		super();
		this.costo = costo;
		this.prezzo = prezzo;
		this.taglia = taglia;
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
		return "TShirt [taglia=" + taglia + ", costo=" + costo + ", prezzo=" + prezzo + "]";
	}




	
}
