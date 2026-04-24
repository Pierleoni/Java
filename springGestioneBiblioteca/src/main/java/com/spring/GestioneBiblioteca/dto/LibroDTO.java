package com.spring.GestioneBiblioteca.dto;


import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class LibroDTO {
	private String titolo, autore, genere, isbn; 
	private int numCopieDisponibili = 1;
	private double prezzo;
	private int annoPubblicazione;
	public LibroDTO() {}
	
	public LibroDTO(String titolo, String autore, String genere, String isbn, int numCopieDisponibili,
			double prezzo, int annoPubblicazione) {
		super();
		this.setTitolo(titolo);
		this.setAutore(autore);
		this.setGenere(genere);
		this.setIsbn(isbn);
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
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		if(isbn==null||isbn.equals("")) {
			throw new NullPointerException("Errore! Il campo \"ISBN\" è vuoto"); 
		}
		
		Pattern p = Pattern.compile("^(\\d{9}[\\dX]|\\d{13})$"); 
		Matcher m = p.matcher(isbn); 
		if(!m.matches()) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + isbn + " non rispetta il pattern richiesto"); 
		}
		this.isbn = isbn;
	}
	public int getNumCopieDisponibili() {
		return numCopieDisponibili;
	}
	public void setNumCopieDisponibili(int numCopieDisponibili) {
		if(numCopieDisponibili<0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + numCopieDisponibili + " non è valido"); 
		}
		this.numCopieDisponibili = numCopieDisponibili;
	}
	public double getPrezzo() {
		return prezzo;
	}
	public void setPrezzo(double prezzo) {
		if(prezzo<0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + prezzo + " non è valido"); 
		}
		this.prezzo = prezzo;
	}
	public int getAnnoPubblicazione() {
		return annoPubblicazione;
	}
	public void setAnnoPubblicazione(int annoPubblicazione) {
		if(annoPubblicazione <= 0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + annoPubblicazione + " non è valido"); 
		}
		this.annoPubblicazione = annoPubblicazione;
	} 
	
	@Override
	public int hashCode() {
		return Objects.hash(isbn);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LibroDTO other = (LibroDTO) obj;
		return Objects.equals(isbn, other.isbn);
	} 
}
