package esempi.java;

import java.time.LocalDate;

public class Professore extends Persona {
	private static int ANNI_SERVIZIO_MAX = 40;
	private double salario; 
	private LocalDate annoAssunzione; 
	

	public Professore(String nome, String cognome, LocalDate annoNascita, String cf, double salario, LocalDate annoAssunzione) throws StringBoundException {
		super(nome, cognome, annoNascita, cf);
//		this.ANNI_SERVIZIO_MAX = 40;
		this.setSalario(salario); 
		this.setAnnoAssunzione(annoAssunzione); 
		
	}


	public double getSalario() {
		return salario;
	}


	public int getAnnoAssunzione() {
		return annoAssunzione.getYear();
	}


	public void setSalario(double salario) {
		if(salario <1_500) {
			throw new IllegalArgumentException("Errore! Il valore immesso: " + salario + " non è valido"); 
		}
		this.salario = salario;
	}


	public void setAnnoAssunzione(LocalDate annoAssunzione) {
		if(annoAssunzione.getYear()<1900) {
			throw new IllegalArgumentException("Errore! Il valore immesso: " + annoAssunzione + " non è valido"); 
		}
		this.annoAssunzione = annoAssunzione;
	}
	
	
	
	
	
	public int calcolaAnniServiziRimanenti() {
		int anniLavorati = LocalDate.now().getYear() - this.getAnnoAssunzione(); 
		int anniRimanenti = ANNI_SERVIZIO_MAX - anniLavorati;
		return anniRimanenti; 	
	}

	
	public double salarioAnnuo() {
		double salarioAnnuo = this.getSalario() *13; 
		return salarioAnnuo; 
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString() + " Salario: " + getSalario() + " Anno di assunzione: " + getAnnoAssunzione();
	}
	
	
	

}
