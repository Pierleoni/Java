package com.spring.GestioneBiblioteca.entity;




public class Biblioteca {
	private String nome, citta; 
	private int annoFondazione;
	
	public Biblioteca() {}
	public Biblioteca(String nome, String citta, int annoFondazione) {
		
		this.setNome(nome);
		this.setCitta(citta);
		this.setAnnoFondazione(annoFondazione);
		 
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome == null || nome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome\" è vuoto"); 
		}
		this.nome = nome;
	}
	public String getCitta() {
		return citta;
	}
	public void setCitta(String citta) {
		if(citta == null||nome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome\" è vuoto"); 
		}
		this.citta = citta;
	}
	public int getAnnoFondazione() {
		return annoFondazione;
	}
	public void setAnnoFondazione(int annoFondazione) {
		if(annoFondazione == 0) {
			throw new IllegalArgumentException("Errore! Il valore: " + annoFondazione + " non è valido."); 
		}
		this.annoFondazione = annoFondazione;
	}
	
	
	

}
