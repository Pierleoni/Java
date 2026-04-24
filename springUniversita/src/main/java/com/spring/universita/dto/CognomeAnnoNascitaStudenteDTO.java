package com.spring.universita.dto;

public class CognomeAnnoNascitaStudenteDTO {
	private String cognome; 
	private int annoNascita; 
	
	public CognomeAnnoNascitaStudenteDTO() {
		// TODO Auto-generated constructor stub
	}

	public CognomeAnnoNascitaStudenteDTO(String cognome, int annoNascita) {
		
		this.setCognome(cognome);
		this.setAnnoNascita(annoNascita);
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		if(cognome.equals(""))
			System.out.println("Errore! Il cognome deve essere compilato");
		this.cognome = cognome;
	}

	public int getAnnoNascita() {
		
		return annoNascita;
	}

	public void setAnnoNascita(int annoNascita) {
		if(annoNascita == 0 || annoNascita<1900)
			System.out.println("Errore! Il valore inserito: " + getAnnoNascita() + " non è valido");
		this.annoNascita = annoNascita;
	}
	
	
	
	
    
	
}
