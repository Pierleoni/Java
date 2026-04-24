package com.spring.rubricaTelefonica.dto;

import java.util.ArrayList;
import java.util.List;

public class ProprietarioNumTotaleDTO {
	List<String> proprietari = new ArrayList<String>(); 
	
	int totale;

	public ProprietarioNumTotaleDTO() {
		
	}
	
	public ProprietarioNumTotaleDTO(List<String> proprietari, int totale) {
		this.setProprietari(proprietari);
		this.setTotale(totale);
	}

	public List<String> getProprietari() {
		return proprietari;
	}

	public void setProprietari(List<String> proprietari) {
		
		this.proprietari = proprietari;
	}

	public int getTotale() {
		return totale;
	}

	public void setTotale(int totale) {
		if(totale<0) {
			throw new IllegalArgumentException("Errore! Il valore: " + totale+ " non è valido");
		}
		this.totale = totale;
	} 
	
	

}
