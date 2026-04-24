package com.spring.rubricaTelefonica.dto;

public class ProprietarioAnnoCreazioneDTO {
	String nomeProprietario; 
	int annoCreazione;
	public ProprietarioAnnoCreazioneDTO() {
		
	}
	public ProprietarioAnnoCreazioneDTO(String nomeProprietario, int annoCreazione) {
		this.setNomeProprietario(nomeProprietario);
		this.setAnnoCreazione(annoCreazione);
	}
	public String getNomeProprietario() {
		return nomeProprietario;
	}
	public void setNomeProprietario(String nomeProprietario) {
		if(nomeProprietario == null||nomeProprietario.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Nome \" è vuoto");
		}
		this.nomeProprietario = nomeProprietario;
	}
	public int getAnnoCreazione() {
		return annoCreazione;
	}
	public void setAnnoCreazione(int annoCreazione) {
		if(annoCreazione==0||annoCreazione<=1900) {
			throw new IllegalArgumentException("Errore! Il valore: " + annoCreazione + " non è valido"); 
		}
		
		this.annoCreazione = annoCreazione;
	}
	
	
	
	
	
	
}
