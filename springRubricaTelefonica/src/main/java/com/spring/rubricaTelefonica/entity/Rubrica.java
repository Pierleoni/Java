package com.spring.rubricaTelefonica.entity;

import java.util.ArrayList;
import java.util.List;

public class Rubrica {
	int id; 
	String nomeProprietario; 
	int annoCreazione;
	// questo atributo servirà in seguito per i metodi avanzati nella service 
	// in particolare: Visualizza i nomi di tutti i proprietari delle rubriche e il loro numero totale
	// Quindi dichiaro attributo e lo inizializzo come ArrayList vuoto
	List<ContattoTelefonico> contatti= new ArrayList<ContattoTelefonico>(); 
	
	
	
	public Rubrica() {
		
	}

	// senza lista — per creare una rubrica nuova vuota
	public Rubrica(int id, String nomeProprietario, int annoCreazione) {
	    this.setId(id);
	    this.setNomeProprietario(nomeProprietario);
	    this.setAnnoCreazione(annoCreazione);
	}
	
	// con lista — per ricostruire una rubrica esistente con i suoi contatti

	public Rubrica(int id, String nomeProprietario, int annoCreazione, List<ContattoTelefonico> contatti) {
		this.setId(id);
		this.setNomeProprietario(nomeProprietario);
		this.setAnnoCreazione(annoCreazione);
		this.contatti = contatti; 
		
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



	public String getNomeProprietario() {
		return nomeProprietario;
	}



	public void setNomeProprietario(String nomeProprietario) {
		if(nomeProprietario == null||nomeProprietario.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome\" è vuoto"); 
		}
		this.nomeProprietario = nomeProprietario;
	}



	public int getAnnoCreazione() {
		return annoCreazione;
	}



	public void setAnnoCreazione(int annoCreazione) {
		if(annoCreazione==0 || annoCreazione<=1900) {
			throw new IllegalArgumentException("Errore! Il valore: " + annoCreazione + " non è valido"); 
		}
		this.annoCreazione = annoCreazione;
	}



	public List<ContattoTelefonico> getContatti() {
		return contatti;
	}


	

	

	
	
	

}
