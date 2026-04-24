package studioMedico;

import java.time.LocalDate;


public class Appuntamento {
	private Medico medico; 
	private Paziente paziente; 
	private LocalDate data; 
	private String ora;
	public Appuntamento(Medico medico, Paziente paziente, LocalDate data, String ora) {
		
		this.medico = medico;
		this.paziente = paziente;
		this.data = data;
		this.ora = ora;
	}
	public Medico getMedico() {
		return medico;
	}
	public Paziente getPaziente() {
		return paziente;
	}
	public LocalDate getData() {
		return data;
	}
	public String getOra() {
		return ora;
	}
	@Override
	public String toString() {
		return "Appuntamento :{ Medico : " + getMedico() + ", getPaziente : " + getPaziente() + ", Data : "
				+ getData() + ", Ora : " + getOra() + "}";
		} 
	
	
	
	
	
	

}
