package com.spring.universita.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.spring.universita.entity.Studente;

public class DAOStudenteMappa {
	Map<String, Studente> mappaStudenti = new HashMap<String, Studente>(); 
	
	// Dichiaro metodo che restituisce un booleano; inserisce gli studenti
	// accetta come parametro un oggetto Studente
	public boolean inserisci(Studente s) {
		// se la mappa contiene la chiave relativa alla matricola
		if(mappaStudenti.containsKey(s.getMatricola())) {
			// restituisco false
			return false; 
		}
		// In caso contrario aggiungo lo studente alla mappa con la relativa chiave che è il suo numero di matricola 
		mappaStudenti.put(s.getMatricola(), s); 
		// E restituisco true
		return true; 
	}
	
	// Dichiaro metodo per cercare lo studente dal suo numero di matricola
	public Studente cercaPerMatricola(String matricola) {
		// se la mappa non contiene la chiave matricola
		if(!mappaStudenti.containsKey(matricola)) {
			// Stampo messaggio di errore
			System.out.println("Errore! Lo studente non è presente nella mappa");
			
		}
		//Altrimenti estraggo il valore associato alla chiave in input e lo retisuisco 
		return mappaStudenti.get(matricola); 
	}
	
	// Dichiaro metodo che restituisce una lista di Studenti
	// Questo metodo seleziona tutti gli studenti
	public List<Studente> selectAll(){
		// Istanzio un arrayList di studente e lo inizializzo estraendo i valori della mappaStudenti
		// E lo restituisco 
		return new ArrayList<Studente>(mappaStudenti.values()); 
	}
	
	// metodo per cancellare uno studente partendo dal numero di matricola(chiave)
	// prende in input la matricola e restituisce uno studente
	public Studente deleteByMatricola(String matricola) {
		// rimuovo la coppia chiave-valore dalla mappa passando come argomento il parametro in input
		// salvo questa operazione in una reference di Studente
		Studente s = mappaStudenti.remove(matricola); 
		// restituisco la reference
		return s; 
	}
	
	
	
	

}
