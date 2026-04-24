package hotel;

public class Room {
	private int numero;
	private int piano; 
	private int numeroPostiLetto;
	public Room(int numero, int piano, int numeroPostiLetto) {
		
		this.numero = numero;
		this.piano = piano;
		this.numeroPostiLetto = numeroPostiLetto;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public int getPiano() {
		return piano;
	}
	public void setPiano(int piano) {
		this.piano = piano;
	}
	public int getNumeroPostiLetto() {
		return numeroPostiLetto;
	}
	public void setNumeroPostiLetto(int numeroPostiLetto) {
		this.numeroPostiLetto = numeroPostiLetto;
	}
	@Override
	public String toString() {
		return "Room :{ Numero camera : " + getNumero() + ", numero piano : " + getPiano() + ", numero posti letto : "
				+ getNumeroPostiLetto() + "}";
	} 
	

	

}
