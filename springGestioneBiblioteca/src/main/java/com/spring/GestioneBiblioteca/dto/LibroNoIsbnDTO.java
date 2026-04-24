package com.spring.GestioneBiblioteca.dto;




public class LibroNoIsbnDTO {
	private String titolo, autore, genere; 
	private int numCopieDisponibili = 1;
	private double prezzo;
	private int annoPubblicazione;
	public LibroNoIsbnDTO() {}
	
	
	
	public LibroNoIsbnDTO(String titolo, String autore, String genere, String isbn, int numCopieDisponibili,
			double prezzo, int annoPubblicazione) {
		this.setTitolo(titolo);
		this.setAutore(autore);
		this.setGenere(genere);
		this.setNumCopieDisponibili(numCopieDisponibili);
		this.setPrezzo(prezzo);
		this.setAnnoPubblicazione(annoPubblicazione);
	}


	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		if(titolo == null|| titolo.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Titolo\" è vuoto"); 
		}
		this.titolo = titolo;
	}
	public String getAutore() {
		return autore;
	}
	public void setAutore(String autore) {
		if (autore==null||autore.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Autore\" è vuoto"); 
		}
		this.autore = autore;
	}
	public String getGenere() {
		return genere;
	}
	public void setGenere(String genere) {
		if (genere==null||genere.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Autore\" è vuoto"); 
		}
		this.genere = genere;
	}
	
	public int getNumCopieDisponibili() {
		return numCopieDisponibili;
	}
	public void setNumCopieDisponibili(int numCopieDisponibili) {
		if(numCopieDisponibili<0) {
			throw new RuntimeException("Errore! Il valore inserito: " + numCopieDisponibili + " non è valido"); 
		}
		this.numCopieDisponibili = numCopieDisponibili;
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		if(prezzo<0) {
			throw new RuntimeException("Errore! Il valore inserito: " + prezzo + " non è valido"); 
		}
		this.prezzo = prezzo;
	}
	public int getAnnoPubblicazione() {
		
		return annoPubblicazione;
	}
	public void setAnnoPubblicazione(int annoPubblicazione) {
		if(annoPubblicazione<=0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + annoPubblicazione + " non è valido."); 
		}
		this.annoPubblicazione = annoPubblicazione;
	} 

}
