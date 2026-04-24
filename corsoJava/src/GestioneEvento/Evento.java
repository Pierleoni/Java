package GestioneEvento;

import java.time.LocalDate;
import java.util.ArrayList;

public class Evento {
	private String nome; 
	private LocalDate data; 
	private ArrayList<Prenotazione> prenotazioni; 
	private boolean chiuso = false;
	private int postiLiberi;
	public Evento(String nome, LocalDate data, boolean chiuso, int postiLiberi) {
		
		this.nome = nome;
		this.data = data;
		this.chiuso = chiuso;
		this.prenotazioni = new ArrayList<Prenotazione>(); 
		this.postiLiberi = postiLiberi;
		
	}
	public String getNome() {
		return nome;
	}
	public LocalDate getData() {
		return data;
	}
	public ArrayList<Prenotazione> getPrenotazioni() {
		return prenotazioni;
	}
	public boolean isChiuso() {
		return chiuso;
	}
	
	public int getPostiLiberi() {
		return postiLiberi;
	}
	
	
	public void setPostiLiberi(int postiLiberi) {
		this.postiLiberi = postiLiberi;
	}
	public void addPrenotazione(ArrayList<Posto> lista, String email) throws ArrayNotObject {
		if (email.equals("")) {
			throw new NullPointerException();
		} 
		if(lista.isEmpty()) {
			throw new ArrayNotObject();
		}
		
		
		Prenotazione pren = new Prenotazione(email); 
		pren.setPosti(lista);	
		prenotazioni.add(pren);
	};
	
	public void annullaPrenotazione(String email) throws LocationError {
		if (email.equals("")) {
			throw new NullPointerException();
		}
		for (Prenotazione prenotazione : prenotazioni) {
			if(prenotazione.getEmail().equals(email) ) {
				prenotazioni.remove(prenotazione);
			}else {
				throw new LocationError();
			}
		}
		
	}
	
	
	
	

}
