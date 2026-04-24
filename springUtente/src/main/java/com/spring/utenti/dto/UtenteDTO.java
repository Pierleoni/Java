package com.spring.utenti.dto;

public class UtenteDTO {
	private int idUtente; 
	private String nome, cognome, mail, telefono;
	
	// creo 2 costruttori perché quello senza argomnti serve a spring per quando fa le trasformazioni da json a java e viceversa
	public UtenteDTO() {
		
	}
	
	public UtenteDTO(int idUtente, String nome, String cognome, String mail, String telefono) {
		super();
		this.idUtente = idUtente;
		this.nome = nome;
		this.cognome = cognome;
		this.mail = mail;
		this.telefono = telefono;
	}

	public int getIdUtente() {
		return idUtente;
	}

	public void setIdUtente(int idUtente) {
		this.idUtente = idUtente;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
	
	
	
	
	
	
	
	

}
