package com.spring.universita.dto;


// Dichiaro nuovo DTO per restituire solo il cognome e l'anno di iscrizione dello studente
public class CognomeAnnoIscrizioneDTO {
	private String cognome; 
	private int annoIscrizione;
	public CognomeAnnoIscrizioneDTO() {
		
	}
	
	
	
	
	public CognomeAnnoIscrizioneDTO(String cognome, int annoIscrizione) {
		
		this.setCognome(cognome);
		this.setAnnoIscrizione(annoIscrizione);
	}




	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		if(cognome.equals(""))
			System.out.println("Errore! Il cognome deve essere valorizzato");
		this.cognome = cognome;
	}
	public int getAnnoIscrizione() {
		return annoIscrizione;
	}
	public void setAnnoIscrizione(int annoIscrizione) {
		if(annoIscrizione == 0|| annoIscrizione<1900)
			System.out.println("Errore! Il valore: " + annoIscrizione + " non è valido");
		
		this.annoIscrizione = annoIscrizione;
	} 
	
	
	
	
	

}
