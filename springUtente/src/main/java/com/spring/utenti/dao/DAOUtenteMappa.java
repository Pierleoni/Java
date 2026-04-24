package com.spring.utenti.dao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.spring.utenti.entity.Utente;

// dichiaro la classe
public class DAOUtenteMappa {
	// inizializzo un hashmap vuoto contenente coppie chiave-valore; le chiavi sono un integer e i valori sono oggetti utente
	private Map<Integer, Utente> mappa = new HashMap<>();
	
	public DAOUtenteMappa() {
		mappa.put(1, new Utente(1, "Marco", "PierLeoni", "marcoP@gmail.com", "1321321321"));
		mappa.put(2, new Utente(2, "Pier", "Damien", "pierD@gmail.com", "12332131"));
		mappa.put(3, new Utente(3, "Ale", "Cole", "aleC@gmail.com", "11233121"));
		mappa.put(4, new Utente(3, "Barbara", "Cole", "barbraraC@gmail.com", "11233121"));
	}

	// dichiaro metodo di inserimento che prende come parametro un oggetto utente 
	public boolean insert(Utente utente) {
		// se la mappa contiene la chiave che corrisponde all'id dell'utente 
		if(mappa.containsKey(utente.getIdUtente())) {
			
			// restituisco false
			return false;
		}
		//altrimenti inserisco nella mappa l'id dell'utente + l'oggetto utente come valore della chiave 
		mappa.put(utente.getIdUtente(), utente);
		// restituisco true 
		return true;

	}
	
	// Metodo per restituire tutti gli Utenti 
	// restituisce una lista di utenti
	public List<Utente> selectAll(){
		// restituisco un ArrayList inizializzato estraendo i valori delle chiavi della mappa 
		return new ArrayList<>(mappa.values());
	}

	// Metodo per selezionare ed estrarre l'utente tramite il suo id 
	public Utente selectById(Integer idUtente) {
		// restituisco l'oggetto Utente estraendo il valore dell'id associato e passato come parametro .get()
		return mappa.get(idUtente);
	}
	
	public Utente delete(Integer idUtente) {
		// rimuovo l'utente associato a alla chiave passato come argomento del remove()
		// non è necessario un for-each perché lo fa il metodo .remove()
		// salvo l'utente rimosso in una reference di utente
		Utente utente = mappa.remove(idUtente);
		// restituisco la reference dell'oggetto 
		return utente;
	}
	
	
	
}
