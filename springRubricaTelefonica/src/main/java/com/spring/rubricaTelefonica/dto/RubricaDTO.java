package com.spring.rubricaTelefonica.dto;

import java.util.ArrayList;
import java.util.List;

public class RubricaDTO {
	int id;
	String nomeProprietario; 
	int annoCreazione;
	List<ContattoTelefonicoDTO> contattiDTO = new ArrayList<ContattoTelefonicoDTO>(); 
	
	
	
	public RubricaDTO() {
		
	}
	// senza lista — per quando il client invia solo i dati base della rubrica
	public RubricaDTO(int id, String nomeProprietario, int annoCreazione) {
	    this.setId(id);
	    this.setNomeProprietario(nomeProprietario);
	    this.setAnnoCreazione(annoCreazione);
	}
	// con lista — per quando il client riceve la rubrica completa con i contatti
	public RubricaDTO(int id,String nomeProprietario, int annoCreazione, List<ContattoTelefonicoDTO> contattiDTO) {
		this.setId(id);
		this.setNomeProprietario(nomeProprietario);
		this.setAnnoCreazione(annoCreazione);
		this.contattiDTO = contattiDTO; 
	}


	

	public int getId() {
		return id;
	}



	public void setId(int id) {
		if(id <= 0) {
			throw new IllegalArgumentException("Errore! Il valore: " + id +" non è valido");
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



	public List<ContattoTelefonicoDTO> getContattiDTO() {
		return contattiDTO;
	}
	
	
}
