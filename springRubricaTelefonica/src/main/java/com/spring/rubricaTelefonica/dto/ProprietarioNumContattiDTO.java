package com.spring.rubricaTelefonica.dto;


public class ProprietarioNumContattiDTO {
	
	String proprietario; 
	int numContatti; 
	public ProprietarioNumContattiDTO() {}; 
	
	
	public ProprietarioNumContattiDTO(String proprietario, int numContatti) {
		
		this.setProprietario(proprietario);
		this.setNumContatti(numContatti);
	}


	public String getProprietario() {
		return proprietario;
	}


	public void setProprietario(String proprietario) {
		if(proprietario==null||proprietario.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Proprietario\" è vuoto "); 
		}
		this.proprietario = proprietario;
	}


	public int getNumContatti() {
		return numContatti;
	}


	public void setNumContatti(int numContatti) {
		if(numContatti < 0) {
            throw new IllegalArgumentException("Errore! Il valore: " + numContatti + " non è valido");
        }
		this.numContatti = numContatti;
	}; 
	
	
	
	
	
	
	
	
	
	
	

}
