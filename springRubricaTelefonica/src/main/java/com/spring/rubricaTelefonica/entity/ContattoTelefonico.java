package com.spring.rubricaTelefonica.entity;

import java.time.LocalDate;


import java.util.regex.Matcher;
import java.util.regex.Pattern;
// classe Entity del contatto
public class ContattoTelefonico {
	int id; 
	// imposto di default il gruppo telefonico a "defualt
	private String nome,cognome, numTelefono ,gruppoTelefonico = "default"; 
	private LocalDate dataNascita;
	// Imposto di default preferito a false
	private boolean preferito = false;
	 public ContattoTelefonico() {
		
	}
	public ContattoTelefonico(int id,String nome, String cognome, String numTelefono, 
			LocalDate dataNascita) {
		this.setId(id);
		this.setNome(nome);
		this.setCognome(cognome);
		this.setNumTelefono(numTelefono);
		this.setGruppoTelefonico(gruppoTelefonico);
		this.setDataNascita(dataNascita);
		this.setPreferito(preferito);
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id<=0) {
			throw new IllegalArgumentException("Errore! Il valore: " + id + " non è valido");
		}
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		// Controllo: se nome punta a un riferimento null in memoria o equivale a una stringa vuota
		if (nome == null||nome.equals("")) {
			// Innalzo una eccezzione
			throw new NullPointerException("Errore! Il campo \"nome\" è vuoto" );
		}
		// Altrimenti inizializzo l'attributo
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		if(cognome == null||cognome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"cognome\" è vuoto");
		}
			
		 
		this.cognome = cognome;
	}
	public String getNumTelefono() {
		return numTelefono;
	}
	public void setNumTelefono(String numTelefono) {
		if(numTelefono == null||numTelefono.equals("")) {
			throw new NullPointerException("Errore! Il campo \"numero di telefono\" è vuoto");
		}
		Pattern p = Pattern.compile("^[\\+]?[(]?[0-9]{3}[)]?[-\\s\\.]?[0-9]{3}[-\\s\\.]?[0-9]{4,6}$");
		Matcher m = p.matcher(numTelefono);
		if(!m.matches()) {
			throw new IllegalArgumentException("Errore! Il valore: " + numTelefono + " non rispetta il formato atteso"); 
		}
		
		this.numTelefono = numTelefono;
	}
	public String getGruppoAppartenenza() {
		return gruppoTelefonico;
	}
	public void setGruppoTelefonico(String gruppoTelefonico) {
		if(gruppoTelefonico == null||gruppoTelefonico.equals("")) {
			this.gruppoTelefonico = "default"; 
			return;
		}
		this.gruppoTelefonico = gruppoTelefonico;
	}
	public LocalDate getDataNascita() {
		return dataNascita;
	}
	public void setDataNascita(LocalDate dataNascita) {
		if(dataNascita.getYear()<1900) {
			throw new IllegalArgumentException("Errore! L'anno inserito" + dataNascita.getYear() + " non è valido");
		}
		this.dataNascita = dataNascita;
	}
	public boolean isPreferito() {
		return preferito;
	}
	public void setPreferito(boolean preferito) {
		this.preferito = preferito;
	}
	
	// Al fine di confrontare gli oggetti di questa classe nel dao ovverrido equals e hashcode
	// Poiché nel dao per inserire un contatto uso .contains(), questo metodo usa l'equals per confrontare gli oggetti
	// E se questa classe non overrida questi due metodi il contains sfrutta l'equals di object che confronta i riferiemnti, non i valori
	// Quindi due oggetti di questa classe con gli stessi dati ma con riferimenti diversi verrebbero considerati diversi
	// E quindi inseriti nella Rubrica 
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContattoTelefonico other = (ContattoTelefonico) obj;
		return id == other.id;
	}
	@Override
	public int hashCode() {
		return Integer.hashCode(id);
	}
	
	
	
	
	
	

}
