package esempi.java;

import java.util.ArrayList;
import java.util.List;

public class Dipartimento {
	
	private String nome; 
	private List<Corso> numeroCorsi = new ArrayList<Corso>(); 
	List<Professore> professori = new ArrayList<Professore>(); 
	private Professore direttoreDip; 
	private double budget;
	public Dipartimento(String nome, Professore direttoreDip, double budget) {
		
		this.setNome(nome);
		
		this.setDirettoreDip(direttoreDip);
		this.setBudget(budget);
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome.equals("")) {
			throw new NullPointerException("Errore! Il campo non deve essere vuoto");
		}
		this.nome = nome;
	}
	public List<Corso> getNumeroCorsi() {
		return numeroCorsi;
	}
	
	
	
	public Professore getDirettoreDip() {
		return direttoreDip;
	}
	public void setDirettoreDip(Professore direttoreDip) {
		if(direttoreDip.getNome().equals("")) {
			throw new NullPointerException("Errore! Il nome del direttore del Dipartimento va specificato");
			
		}
		
		if (direttoreDip.calcolaEta()<50) {
			throw new IllegalArgumentException("Il direttore deve avere almeno 50 anni");
		}
		this.direttoreDip = direttoreDip;
	}
	public double getBudget() {
		return budget;
	}
	public void setBudget(double budget) {
		if(budget<=1_000) {
			throw new IllegalArgumentException("Errore! Il budget: " + budget + " non è valido"); 
		}
		this.budget = budget;
	}
	public List<Professore> getProfessori() {
		return professori;
	}
	
	
//	public List<Corso> aggiungiCorsi(Corso c) {
//		if(numero)
//	}
	
	public int calcolaNumTotCorsi() {
		int numTotCorsi = numeroCorsi.size(); 
		return numTotCorsi; 
	}
	
	@Override
	public String toString() {
		return "Dipartimento :{ Nome del dipartimento : " + getNome() + ", Numero dei corsi : " + calcolaNumTotCorsi()
				+ ", Direttore del Dipartimento : " + getDirettoreDip() + ", Budget : " + getBudget()
				+ ", Lista dei professori : " + getProfessori() + "}";
	} 
	
	
	
	
	
	
	

}
