package designPattern.composite;

public class Posto {
	private int numeroPosto; 
	private char fila;
	public Posto(int numeroPosto, char fila) {
		
		this.setNumeroPosto(numeroPosto);
		this.setFila(fila);
	}
	public Posto() {
		
	}
	public int getNumeroPosto() {
		return numeroPosto;
	}
	public void setNumeroPosto(int numeroPosto) {
		this.numeroPosto = numeroPosto;
	}
	public char getFila() {
		return fila;
	}
	public void setFila(char fila) {
		this.fila = fila;
	}
	@Override
	public String toString() {
		return "Posto :{ numero posto : " + getNumeroPosto() + ", fila posto : " + getFila() + "}";
	} 
	
	
	

}
