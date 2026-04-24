package com.spring.ReportProdotti.entity;

public class Prodotto {
	private int id; 
	private String marca, modello, descrizione, categoria; 
	private double prezzoConsigliato, prezzoMassimo; 
	private int quantita;
	public Prodotto() {
		
	}
	public Prodotto(int id, String marca, String modello, String descrizione, String categoria,
			double prezzoConsigliato, double prezzoMassimo, int quantita) {
		
		this.setId(id);
		this.setMarca(marca);
		this.setModello(modello);
		this.setDescrizione(descrizione);
		this.setCategoria(categoria);
		this.setPrezzoConsigliato(prezzoConsigliato);
		this.setPrezzoMassimo(prezzoMassimo);
		this.setQuantità(quantita);
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		if(id<=0) {
			throw new RuntimeException("Errore! Il valore inserito: " + id + " non è valido");
		}
		this.id = id;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		if(marca==null||marca.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Marca\" è vuoto"); 
		}
		this.marca = marca;
	}
	public String getModello() {
		return modello;
	}
	public void setModello(String modello) {
		if(modello==null||modello.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Modello\" è vuoto."); 
		}
		this.modello = modello;
	}
	public String getDescrizione() {
		return descrizione;
	}
	public void setDescrizione(String descrizione) {
		if(descrizione==null||descrizione.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Descrizione\" è vuoto."); 
		}
		this.descrizione = descrizione;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		if(categoria==null||categoria.equals("")) {
			throw new NullPointerException("Errore! Il campo \"Categoria\" è vuoto."); 
		}
		this.categoria = categoria;
	}
	public double getPrezzoConsigliato() {
		return prezzoConsigliato;
	}
	public void setPrezzoConsigliato(double prezzoConsigliato) {
		if(prezzoConsigliato<=0.00) {
			throw new RuntimeException("Errore! Il valore: " + prezzoConsigliato +  " non è valido"); 
		}
		this.prezzoConsigliato = prezzoConsigliato;
	}
	public double getPrezzoMassimo() {
		return prezzoMassimo;
	}
	public void setPrezzoMassimo(double prezzoMassimo) {
		if (prezzoMassimo<=0.00 || prezzoMassimo<=getPrezzoConsigliato()) {
			throw new RuntimeException("Errore! Il valore: " +  prezzoMassimo + " non è valido"); 
		}
		this.prezzoMassimo = prezzoMassimo;
	}
	public int getQuantità() {
		return quantita;
	}
	public void setQuantità(int quantita) {
		
		this.quantita = quantita;
	}
	
	
	
	
	
	
}
