package com.spring.rubricaTelefonica.dto;

public class NomeCognomeGruppoContattoTelefonicoDTO {
	private String nome, cognome, gruppo = "default";

	
	
	
	
	
	
	
	public NomeCognomeGruppoContattoTelefonicoDTO() {
		
	}
	
	
	
	
	public NomeCognomeGruppoContattoTelefonicoDTO(String nome, String cognome, String gruppo) {
		
		this.setNome(nome);
		this.setCognome(cognome);
		this.setGruppo(gruppo);
	}




	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if(nome == null||nome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"nome\" deve essere valorizzato");
		}
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		if(cognome == null || cognome.equals("")) {
			throw new NullPointerException("Errore! Il campo \"cognome\" deve essere valorizzato");
		}
		this.cognome = cognome;
	}

	public String getGruppo() {
		return gruppo;
	}

	public void setGruppo(String gruppo) {
		if(gruppo == null||gruppo.equals("")) {
			this.gruppo = "default"; 
			return;
		}
		
		this.gruppo = gruppo;
	} 
	
	

}
