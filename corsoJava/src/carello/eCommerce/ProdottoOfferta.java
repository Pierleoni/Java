package carello.eCommerce;

public class ProdottoOfferta extends Prodotto {
	
	private double sconto; 
	public ProdottoOfferta(int id, String descrizione, int quantita, double prezzo, double sconto) {
		super(id, descrizione, quantita, prezzo);
		this.setSconto(sconto);
	}
	public double getSconto() {
		return sconto;
	}
	public void setSconto(double sconto) {
		if(sconto>=0 && sconto <=1) {
			
			this.sconto = sconto;
			this.setPrezzo(this.getPrezzo() - (this.getPrezzo()*getSconto()));
		}else {
			throw new IllegalArgumentException("Valore non valido!");
		}
	}
	@Override
	public String toString() {
		return super.toString() +  " sconto : " + getSconto();
	}
	
	
	
	

}
