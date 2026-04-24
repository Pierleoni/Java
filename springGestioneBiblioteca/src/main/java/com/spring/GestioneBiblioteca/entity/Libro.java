package com.spring.GestioneBiblioteca.entity;


import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


// classe entity di Libro
public class Libro {
	
	private String titolo, autore, genere, isbn; 
	// Inizializzo di default il numero di copie disponibili a 1 
	private int numCopieDisponibili = 1;
	private double prezzo;
	private int annoPubblicazione; 
	public Libro() {}
	public Libro(String titolo, String autore, String genere, String isbn, int numCopieDisponibili, double prezzo, int annoPubblicazione) {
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
		// Controllo: se l'oggetto titolo punta a null,
		// OR il valore equivale a una stringa vuota 
		if(titolo == null|| titolo.equals("")) {
			// Sollevo un eccezzione 
			throw new NullPointerException("Errore! Il campo \"Titolo\" è vuoto"); 
		}
		// ALtrimenti inzializzo l'attributo a uno stato valido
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
	// Setter per il codice ISBN del libro
	public void setIsbn(String isbn) {
		// Se la reference isbn punta a null
		// OR equivale a una Stringa vuota 
		if(isbn==null||isbn.equals("")) {
			// Sollevo l'errore
			throw new NullPointerException("Errore! Il campo \"ISBN\" è vuoto"); 
		}
		// Dichiaro oggetto p:Pattern
		// questo oggetto punta all'invocazione del metodo statico compile 
		// In altre parole è questo il pattern da rispettare affinche compili un codice ISBN 
		Pattern p = Pattern.compile("^(\\d{9}[\\dX]|\\d{13})$"); 
		// QUindi se l'oggetto p:Pattern deve matchare con il parametro di input
		// Referenzio questo controllo tramite reference m:Matcher
		Matcher m = p.matcher(isbn); 
		// Se m non matchia con il pattern 
		if(!m.matches()) {
			// Innalzo l'eccezzione 
			throw new IllegalArgumentException("Errore! Il valore inserito: " + isbn + " non rispetta il pattern richiesto"); 
		}
		// Altrimenti sollevo inizializzo l'attributo a uno stato valido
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
		if(annoPubblicazione == 0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + annoPubblicazione + " non è valido."); 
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
		Libro other = (Libro) obj;
		return Objects.equals(isbn, other.isbn);
	} 
	
	
	
	
	
	
	
	

}
