package com.spring.GestioneBiblioteca.dto;




public class BibliotecaDTO {
	private String nome, citta; 
	private int annoFondazione;
	
	public BibliotecaDTO() {}
	
public BibliotecaDTO(String nome, String citta, int annoFondazione) {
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
		this.annoFondazione = annoFondazione;
	}
	
	
}
