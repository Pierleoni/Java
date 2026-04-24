package designPattern.factoryMethod;
public class Zaino implements Prodotto {

	private double costo, prezzo;
	private String marca;
	
	public Zaino() {
		
	}
	public Zaino(double costo, double prezzo, String marca) {
		super();
		this.costo = costo;
		this.prezzo = prezzo;
		this.marca = marca;
	}
	
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public void setCosto(double costo) {
		this.costo = costo;
	}

	public void setPrezzo(double prezzo) {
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
		return "Zaino [costo=" + costo + ", prezzo=" + prezzo + ", marca=" + marca + "]";
	}

}
