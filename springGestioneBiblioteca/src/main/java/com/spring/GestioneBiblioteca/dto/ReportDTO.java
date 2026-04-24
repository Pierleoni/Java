package com.spring.GestioneBiblioteca.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportDTO {
	private List<String> etichettaLibri, autoriNonDisponibili = new ArrayList<String>(); 
	private int totaleCopieDisponibili;
	private double mediaPrezzi; 
	private long numeroLibriNonDisponibili; 
	Map<String, List<String>> libriPerGenere = new HashMap<String, List<String>>();
	public ReportDTO() {}
	public ReportDTO(List<String> etichettaLibri, List<String> autoriNonDisponibili, int totaleCopieDisponibili,
			long numeroLibriNonDisponibili, double mediaPrezzi, Map<String, List<String>> libriPerGenere) {
		
		this.etichettaLibri = etichettaLibri;
		this.autoriNonDisponibili = autoriNonDisponibili;
		this.setTotaleCopieDisponibili(totaleCopieDisponibili);
		this.setNumeroLibriNonDisponibili(numeroLibriNonDisponibili);
		this.setMediaPrezzi(mediaPrezzi);
		this.libriPerGenere = libriPerGenere;
	}

	public int getTotaleCopieDisponibili() {
		return totaleCopieDisponibili;
	}
	public void setTotaleCopieDisponibili(int totaleCopieDisponibili) {
		
		this.totaleCopieDisponibili = totaleCopieDisponibili;
	}
	public long getNumeroLibriNonDisponibili() {
		return numeroLibriNonDisponibili;
	}
	public void setNumeroLibriNonDisponibili(long numeroLibriNonDisponibili) {
		if(numeroLibriNonDisponibili<0) {
			throw new ArithmeticException("Errore! Il valore: " + numeroLibriNonDisponibili + " non è valido"); 
		}
		this.numeroLibriNonDisponibili = numeroLibriNonDisponibili;
	}
	public double getMediaPrezzi() {
		
		return mediaPrezzi;
	}
	public void setMediaPrezzi(double mediaPrezzi) {
		if(mediaPrezzi<0.00) {
			throw new ArithmeticException("Errore! Il valore: " + mediaPrezzi  + " non è valido"); 
		}
		this.mediaPrezzi = mediaPrezzi;
	}
	public List<String> getEtichettaLibri() {
		return etichettaLibri;
	}
	public List<String> getAutoriNonDisponibili() {
		return autoriNonDisponibili;
	}
	public Map<String, List<String>> getLibriPerGenere() {
		return libriPerGenere;
	}
	
	
	
	

}
