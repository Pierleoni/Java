package com.spring.universita.dto;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StudenteDTO {
	private String matricola, nome, cognome, indirizzo; 
	private int annoNascita, annoImm;
	public StudenteDTO() {
		
	}
	public StudenteDTO(String matricola, String nome, String cognome, String indirizzo, int annoNascita,
			int annoImm) {
		super();
		this.setMatricola(matricola);
		this.setNome(nome);
		this.setCognome(cognome);
		this.setIndirizzo(indirizzo);
		this.setAnnoNascita(annoNascita);
		this.setAnnoImm(annoImm);
		
	}
	
	public String getMatricola() {
		return matricola;
	}
	public void setMatricola(String matricola) {
		if(matricola.equals("")) {
			System.out.println("Errore!");
		}
		
		Pattern p = Pattern.compile("[0-9]{6}");
		Matcher m = p.matcher(matricola); 
		if(!m.matches()) {
			System.out.println("Errore! Il valore inserito: " + matricola + " non è valido.");
		}
		
		this.matricola = matricola;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome.equals("")) {
			System.out.println("Errore! Campo vuoto");
		}
		this.nome = nome;
	}
	public String getCognome() {
		return cognome;
	}
	public void setCognome(String cognome) {
		if(cognome.equals("")) {
			System.out.println("Errore! Campo vuoto");
		}
		this.cognome = cognome;
	}
	public String getIndirizzo() {
		return indirizzo;
	}
	public void setIndirizzo(String indirizzo) {
		if(indirizzo.equals("")) {
			System.out.println("Errore! Campo vuoto");
		}
		this.indirizzo = indirizzo;
	}
	public int getAnnoNascita() {
		return annoNascita;
	}
	public void setAnnoNascita(int annoNascita) {
		if(annoNascita ==0|| annoNascita<1900) {
			System.out.println("Errore! Il valore inserito: " + annoNascita + " non è valido.");
		}
		this.annoNascita = annoNascita;
	}
	public int getAnnoImm() {
		return annoImm;
	}
	public void setAnnoImm(int annoImm) {
		if(annoImm ==0|| annoImm<1900) {
			System.out.println("Errore! Il valore inserito: " + annoNascita + " non è valido.");
		}
		this.annoImm = annoImm;
	}

	
	

}
