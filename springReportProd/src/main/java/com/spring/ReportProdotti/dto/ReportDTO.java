package com.spring.ReportProdotti.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportDTO {
	private List<String> elencoProdotti = new ArrayList<String>(); 
	private int numTotPezziDisponibili; 
	private int numPezziNonDisponibili;
	private double mediaPrezzi; 
	private List<String> elencoModelliProdottiNonDisponibili = new ArrayList<String>();
	// opzionale
	Map<String, List<Integer>> elencoIDProdottiPerCategoria = new HashMap<String, List<Integer>>();
	public ReportDTO() {}
	
//	public ReportDTO(int numTotPezziDisponibili, int numPezziNonDisponibili, double mediaPrezzi) {
//		
//		this.setNumTotPezziDisponibili(numTotPezziDisponibili);
//		this.setNumPezziNonDisponibili(numPezziNonDisponibili);
//		this.setMediaPrezzi(mediaPrezzi);
//	}

	public ReportDTO(List<String> elencoProdotti, int numTotPezziDisponibili, int numPezziNonDisponibili,
			double mediaPrezzi, List<String> elencoModelliProdottiNonDisponibili,
			Map<String, List<Integer>> elencoIDProdottiPerCategoria) {
		
		this.elencoProdotti = elencoProdotti;
		this.setNumTotPezziDisponibili(numTotPezziDisponibili);
		this.setNumPezziNonDisponibili(numPezziNonDisponibili);
		this.setMediaPrezzi(mediaPrezzi);
		this.elencoModelliProdottiNonDisponibili = elencoModelliProdottiNonDisponibili;
		this.elencoIDProdottiPerCategoria = elencoIDProdottiPerCategoria;
	}


	public List<String> getElencoProdotti() {
		return elencoProdotti;
	}
	
	public int getNumTotPezziDisponibili() {
		return numTotPezziDisponibili;
	}
	public void setNumTotPezziDisponibili(int numTotPezziDisponibili) {
		if(numTotPezziDisponibili<0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + numTotPezziDisponibili + " non è valido."); 
		}
		this.numTotPezziDisponibili = numTotPezziDisponibili;
	}
	public int getNumPezziNonDisponibili() {
		return numPezziNonDisponibili;
	}
	public void setNumPezziNonDisponibili(int numPezziNonDisponibili) {
		if(numPezziNonDisponibili<0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + numPezziNonDisponibili + " non è valido.");
		}
		this.numPezziNonDisponibili = numPezziNonDisponibili;
	}
	public double getMediaPrezzi() {
		return mediaPrezzi;
	}
	public void setMediaPrezzi(double mediaPrezzi) {
		if(mediaPrezzi<0) {
			throw new IllegalArgumentException("Errore! Il valore inserito: " + mediaPrezzi + " non è valido.");
		}
		this.mediaPrezzi = mediaPrezzi;
	}
	public List<String> getElencoProdottiNonDisponibili() {
		return elencoModelliProdottiNonDisponibili;
	}
	
	public Map<String, List<Integer>> getElencoIDProdottiPerCategoria() {
		return elencoIDProdottiPerCategoria;
	}
	
	
	
	
	
	
	

}
