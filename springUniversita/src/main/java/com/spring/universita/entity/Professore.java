package com.spring.universita.entity;

public class Professore {
	private int id; 
	private String nome,cognome, materia;
	public Professore(int id, String nome, String cognome, String materia) {
		
		this.setId(id);
		this.setNome(nome);
		this.setCognome(cognome);
		this.setMateria(materia);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id<=0) {
			System.out.println("Errore! L'id deve essere maggiore di 0");
		}
		this.id = id;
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
	public String getMateria() {
		return materia;
	}
	public void setMateria(String materia) {
		if(materia.equals("")) {
			System.out.println("Errore! Campo vuoto");
		}
		this.materia = materia;
	} 
	
	
	

}
